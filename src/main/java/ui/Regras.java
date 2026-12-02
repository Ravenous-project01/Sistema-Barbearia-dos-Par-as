package ui;

import javax.swing.table.DefaultTableModel;

/** Regras de negócio do minimundo aplicadas na camada de interface (validações antes de salvar). */
public final class Regras {
	private Regras() {}

	private static final int INICIO_EXPEDIENTE = 9 * 60;
	private static final int FIM_EXPEDIENTE = 19 * 60;

	public static ControladorCrud.Regra todas(final ControladorCrud.Regra... regras) {
		return new ControladorCrud.Regra() {
			public String aplicar(Object[] l, DefaultTableModel m, int e) {
				for (ControladorCrud.Regra r : regras) {
					String erro = r.aplicar(l, m, e);
					if (erro != null) return erro;
				}
				return null;
			}
		};
	}

	/** Exige datas no formato dd/mm/aaaa nas colunas indicadas. */
	public static ControladorCrud.Regra datas(final int... colunas) {
		return new ControladorCrud.Regra() {
			public String aplicar(Object[] l, DefaultTableModel m, int e) {
				for (int c : colunas) {
					String v = String.valueOf(l[c]);
					if (!dataValida(v)) return "Data inválida em \"" + m.getColumnName(c) + "\". Use dd/mm/aaaa.";
				}
				return null;
			}
		};
	}

	/** Exige valores numéricos (ex.: 45,00) nas colunas indicadas. */
	public static ControladorCrud.Regra numeros(final int... colunas) {
		return new ControladorCrud.Regra() {
			public String aplicar(Object[] l, DefaultTableModel m, int e) {
				for (int c : colunas) {
					String v = String.valueOf(l[c]).replace(',', '.');
					try { Double.parseDouble(v); }
					catch (NumberFormatException ex) { return "Valor inválido em \"" + m.getColumnName(c) + "\"."; }
				}
				return null;
			}
		};
	}

	/** Exige que o término da assinatura não seja anterior ao início. */
	public static ControladorCrud.Regra periodo(final int colInicio, final int colFim) {
		return new ControladorCrud.Regra() {
			public String aplicar(Object[] l, DefaultTableModel m, int e) {
				String a = String.valueOf(l[colInicio]), b = String.valueOf(l[colFim]);
				if (dataValida(a) && dataValida(b) && chave(b) < chave(a)) return "O término não pode ser anterior ao início.";
				return null;
			}
		};
	}

	/**
	 * Evita conflito de horário do mesmo barbeiro (data + horário + duração do serviço),
	 * ignorando agendamentos cancelados. O layout das colunas informadas é o do formulário que chama a regra;
	 * a checagem em si roda no modelo global {@link DadosExemplo#AGENDAMENTOS}.
	 */
	public static ControladorCrud.Regra agendamento(final int cCliente, final int cBarbeiro, final int cServico,
			final int cData, final int cHora, final int cDuracao, final String clientePadrao) {
		return new ControladorCrud.Regra() {
			public String aplicar(Object[] l, DefaultTableModel proprio, int editando) {
				String barbeiro = String.valueOf(l[cBarbeiro]);
				String servico = String.valueOf(l[cServico]);
				String data = String.valueOf(l[cData]);
				String hora = String.valueOf(l[cHora]);
				if (!dataValida(data)) return "Data inválida. Use dd/mm/aaaa.";
				if (!hora.matches("\\d{1,2}:\\d{2}")) return "Horário inválido. Use hh:mm.";
				int ini = minutos(hora);
				if (ini < 0) return "Horário inválido. Use hh:mm.";
				int dur = DadosExemplo.duracao(servico);
				l[cDuracao] = String.valueOf(dur);
				if (ini < INICIO_EXPEDIENTE || ini + dur > FIM_EXPEDIENTE)
					return "Fora do expediente (09:00 às 19:00) para um serviço de " + dur + " min.";
				DefaultTableModel g = DadosExemplo.AGENDAMENTOS;
				String idAtual = String.valueOf(l[0]);
				boolean existe = false;
				int linhaGlobal = -1, maxId = 0;
				for (int i = 0; i < g.getRowCount(); i++) {
					String id = String.valueOf(g.getValueAt(i, 0));
					maxId = Math.max(maxId, Integer.parseInt(id));
					if (editando >= 0 && id.equals(idAtual)) { linhaGlobal = i; existe = true; continue; }
					if (!barbeiro.equals(g.getValueAt(i, 2))) continue;
					if (!data.equals(g.getValueAt(i, 4))) continue;
					if ("Cancelado".equals(g.getValueAt(i, 7))) continue;
					int oi = minutos(String.valueOf(g.getValueAt(i, 5)));
					int od = Integer.parseInt(String.valueOf(g.getValueAt(i, 6)));
					if (ini < oi + od && oi < ini + dur)
						return "Conflito: " + barbeiro + " já está ocupado das " + g.getValueAt(i, 5) + " às " + formatar(oi + od) + ".";
				}
				if (editando < 0) l[0] = String.valueOf(maxId + 1);
				if (g != proprio) {
					Object[] global = {l[0], cCliente >= 0 ? l[cCliente] : clientePadrao, barbeiro, servico, data, hora, String.valueOf(dur), "Solicitado"};
					if (existe) {
						for (int c = 0; c < 7; c++) g.setValueAt(global[c], linhaGlobal, c);
					} else g.addRow(global);
				}
				return null;
			}
		};
	}

	/**
	 * Atendimento ligado a um agendamento ("#6"): cliente e serviço vêm do agendamento,
	 * e um atendimento "Realizado" conclui o agendamento.
	 */
	public static ControladorCrud.Regra atendimentoVinculado(final int cAgendamento, final int cCliente,
			final int cServico, final int cSituacao) {
		return new ControladorCrud.Regra() {
			public String aplicar(Object[] l, DefaultTableModel m, int editando) {
				String id = String.valueOf(l[cAgendamento]).replace("#", "");
				DefaultTableModel g = DadosExemplo.AGENDAMENTOS;
				for (int i = 0; i < g.getRowCount(); i++) {
					if (String.valueOf(g.getValueAt(i, 0)).equals(id)) {
						l[cCliente] = g.getValueAt(i, 1);
						l[cServico] = g.getValueAt(i, 3);
						if ("Realizado".equals(l[cSituacao])) g.setValueAt("Concluído", i, 7);
						return null;
					}
				}
				return "Agendamento não encontrado.";
			}
		};
	}

	// ---------- utilitários ----------
	static boolean dataValida(String v) {
		if (!v.matches("\\d{2}/\\d{2}/\\d{4}")) return false;
		int d = Integer.parseInt(v.substring(0, 2)), mes = Integer.parseInt(v.substring(3, 5));
		return d >= 1 && d <= 31 && mes >= 1 && mes <= 12;
	}

	private static int chave(String data) {
		return Integer.parseInt(data.substring(6) + data.substring(3, 5) + data.substring(0, 2));
	}

	private static int minutos(String hora) {
		String[] p = hora.split(":");
		int h = Integer.parseInt(p[0]), m = Integer.parseInt(p[1]);
		return (h > 23 || m > 59) ? -1 : h * 60 + m;
	}

	private static String formatar(int min) {
		return String.format("%02d:%02d", min / 60, min % 60);
	}
}
