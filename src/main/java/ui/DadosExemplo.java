package ui;

import java.util.*;
import javax.swing.table.DefaultTableModel;

/**
 * Dados fictícios só para a prévia do design. Quando o banco de dados existir,
 * cada tela passa a receber as linhas de um DAO no lugar destes arrays.
 * As colunas seguem as entidades do minimundo.
 */
public final class DadosExemplo {
	private DadosExemplo() {}

	public static final String HOJE = "03/11/2026";
	public static final String CLIENTE_LOGADO = "João Pedro Almeida";
	public static final String BARBEIRO_LOGADO = "Rafael Lima";
	public static final String GERENTE_LOGADO = "Marcos Vinícius";

	public static final String[] COL_CLIENTES = {"ID", "Nome", "CPF", "Telefone", "E-mail", "Cadastro", "Situação"};
	public static final Object[][] CLIENTES = {
		{"1", "João Pedro Almeida", "111.222.333-44", "(81) 99111-0001", "joao.pedro@email.com", "10/08/2026", "Ativo"},
		{"2", "Carlos Eduardo Reis", "222.333.444-55", "(81) 99111-0002", "carlos.reis@email.com", "22/08/2026", "Ativo"},
		{"3", "Lucas Mendes", "333.444.555-66", "(81) 99111-0003", "lucas.mendes@email.com", "05/09/2026", "Ativo"},
		{"4", "André Souza", "444.555.666-77", "(81) 99111-0004", "andre.souza@email.com", "01/07/2026", "Inativo"},
		{"5", "Pedro Henrique Lima", "555.666.777-88", "(81) 99111-0005", "pedro.lima@email.com", "30/09/2026", "Ativo"},
	};

	public static final String[] COL_BARBEIROS = {"ID", "Nome", "Telefone", "Especialidade", "Situação"};
	public static final Object[][] BARBEIROS = {
		{"1", "Rafael Lima", "(81) 98888-0001", "Degradê e corte moderno", "Ativo"},
		{"2", "Bruno Costa", "(81) 98888-0002", "Barba e navalha", "Ativo"},
		{"3", "Diego Santos", "(81) 98888-0003", "Corte clássico e química", "Ativo"},
		{"4", "Tiago Nunes", "(81) 98888-0004", "Pigmentação", "Inativo"},
	};

	public static final String[] COL_SERVICOS = {"ID", "Nome", "Descrição", "Preço (R$)", "Duração (min)"};
	public static final Object[][] SERVICOS = {
		{"1", "Corte masculino", "Corte na máquina ou tesoura com acabamento", "45,00", "40"},
		{"2", "Barba", "Barba com toalha quente e navalha", "30,00", "30"},
		{"3", "Corte + Barba", "Combo completo de corte e barba", "65,00", "60"},
		{"4", "Sobrancelha", "Design de sobrancelha com navalha", "15,00", "15"},
		{"5", "Pigmentação", "Pigmentação de barba ou cabelo", "50,00", "45"},
		{"6", "Hidratação capilar", "Tratamento com máscara hidratante", "35,00", "30"},
	};

	public static final String[] COL_PLANOS = {"ID", "Nome", "Descrição", "Valor (R$)", "Validade (dias)", "Condições de utilização"};
	public static final Object[][] PLANOS = {
		{"1", "Plano Básico", "Cortes mensais para manter o visual", "80,00", "30", "Uso individual; não acumula para o mês seguinte"},
		{"2", "Plano Premium", "Corte ilimitado e barba", "150,00", "30", "Corte ilimitado; barba limitada a 4 por mês"},
		{"3", "Plano Trimestral", "Economia para quem não abre mão", "210,00", "90", "Pagamento único; uso distribuído nos 90 dias"},
	};

	public static final String[] COL_PLANO_SERVICO = {"Plano", "Serviço", "Limite de uso"};
	public static final Object[][] PLANO_SERVICO = {
		{"Plano Básico", "Corte masculino", "2"},
		{"Plano Premium", "Corte masculino", "Ilimitado"},
		{"Plano Premium", "Barba", "4"},
		{"Plano Premium", "Sobrancelha", "2"},
		{"Plano Trimestral", "Corte masculino", "6"},
		{"Plano Trimestral", "Barba", "3"},
	};

	public static final String[] COL_ASSINATURAS = {"ID", "Cliente", "Plano", "Início", "Término", "Situação"};
	public static final Object[][] ASSINATURAS = {
		{"1", "João Pedro Almeida", "Plano Premium", "15/10/2026", "14/11/2026", "Ativa"},
		{"2", "Carlos Eduardo Reis", "Plano Básico", "01/09/2026", "01/10/2026", "Vencida"},
		{"3", "Lucas Mendes", "Plano Trimestral", "20/09/2026", "19/12/2026", "Ativa"},
		{"4", "Pedro Henrique Lima", "Plano Básico", "10/10/2026", "09/11/2026", "Ativa"},
		{"5", "André Souza", "Plano Premium", "01/08/2026", "31/08/2026", "Cancelada"},
	};

	public static final String[] COL_AGENDAMENTOS = {"ID", "Cliente", "Barbeiro", "Serviço", "Data", "Horário", "Duração (min)", "Situação"};
	private static final Object[][] AGENDAMENTOS_INICIAIS = {
		{"1", "João Pedro Almeida", "Rafael Lima", "Corte masculino", "05/11/2026", "14:00", "40", "Confirmado"},
		{"2", "Carlos Eduardo Reis", "Rafael Lima", "Corte + Barba", "05/11/2026", "15:00", "60", "Solicitado"},
		{"3", "Lucas Mendes", "Bruno Costa", "Barba", "05/11/2026", "10:00", "30", "Confirmado"},
		{"4", "Pedro Henrique Lima", "Diego Santos", "Corte masculino", "04/11/2026", "16:00", "40", "Confirmado"},
		{"5", "João Pedro Almeida", "Bruno Costa", "Barba", "20/10/2026", "11:00", "30", "Concluído"},
		{"6", "João Pedro Almeida", "Rafael Lima", "Corte masculino", "06/10/2026", "15:00", "40", "Concluído"},
		{"7", "Carlos Eduardo Reis", "Diego Santos", "Corte masculino", "03/11/2026", "09:30", "40", "Confirmado"},
		{"8", "Lucas Mendes", "Rafael Lima", "Sobrancelha", "19/10/2026", "09:00", "15", "Cancelado"},
		{"9", "Pedro Henrique Lima", "Bruno Costa", "Corte + Barba", "03/11/2026", "15:00", "60", "Confirmado"},
	};
	/** Modelo único de agendamentos: o gerente edita, o cliente solicita e todos validam conflitos nele. */
	public static final DefaultTableModel AGENDAMENTOS = new DefaultTableModel(AGENDAMENTOS_INICIAIS, COL_AGENDAMENTOS) {
		private static final long serialVersionUID = 1L;
		@Override
		public boolean isCellEditable(int r, int c) { return false; }
	};

	public static final String[] COL_PAGAMENTOS = {"ID", "Cliente", "Vínculo", "Valor (R$)", "Data", "Forma", "Situação", "Registrado por"};
	public static final Object[][] PAGAMENTOS = {
		{"1", "João Pedro Almeida", "Assinatura #1", "150,00", "15/10/2026", "Pix", "Confirmado", "Marcos Vinícius"},
		{"2", "Carlos Eduardo Reis", "Assinatura #2", "80,00", "01/09/2026", "Cartão", "Confirmado", "Marcos Vinícius"},
		{"3", "Lucas Mendes", "Assinatura #3", "210,00", "20/09/2026", "Dinheiro", "Confirmado", "Marcos Vinícius"},
		{"4", "Pedro Henrique Lima", "Assinatura #4", "80,00", "10/10/2026", "Pix", "Pendente", "Marcos Vinícius"},
		{"5", "João Pedro Almeida", "Atendimento #5", "30,00", "20/10/2026", "Dinheiro", "Confirmado", "Marcos Vinícius"},
		{"6", "Carlos Eduardo Reis", "Assinatura #2", "80,00", "01/10/2026", "Boleto", "Em atraso", "Marcos Vinícius"},
		{"7", "Carlos Eduardo Reis", "Atendimento #7", "45,00", "03/11/2026", "Pix", "Pendente", "Marcos Vinícius"},
	};

	public static final String[] COL_ATENDIMENTOS = {"ID", "Agendamento", "Cliente", "Barbeiro", "Serviço", "Realização", "Situação", "Observações"};
	public static final Object[][] ATENDIMENTOS = {
		{"1", "#6", "João Pedro Almeida", "Rafael Lima", "Corte masculino", "06/10/2026", "Realizado", "Degradê baixo, máquina 1 nas laterais"},
		{"2", "#5", "João Pedro Almeida", "Bruno Costa", "Barba", "20/10/2026", "Realizado", "Barba desenhada; pediu mais curta na próxima"},
		{"3", "#7", "Carlos Eduardo Reis", "Diego Santos", "Corte masculino", "03/11/2026", "Realizado", "Corte clássico na tesoura"},
		{"4", "#8", "Lucas Mendes", "Rafael Lima", "Sobrancelha", "19/10/2026", "Não compareceu", "Cancelado pelo cliente em cima da hora"},
	};

	// ---------- visões derivadas ----------
	public static int duracao(String servico) {
		for (Object[] s : SERVICOS) if (s[1].equals(servico)) return Integer.parseInt((String) s[4]);
		return 30;
	}

	public static String[] nomes(Object[][] linhas, int coluna) {
		String[] r = new String[linhas.length];
		for (int i = 0; i < linhas.length; i++) r[i] = String.valueOf(linhas[i][coluna]);
		return r;
	}

	public static String[] nomesAtivos(Object[][] linhas, int coluna, int colSituacao) {
		List<String> r = new ArrayList<String>();
		for (Object[] l : linhas) if ("Ativo".equals(l[colSituacao])) r.add(String.valueOf(l[coluna]));
		return r.toArray(new String[0]);
	}

	/** Agendamentos de um cliente: ID, Serviço, Barbeiro, Data, Horário, Duração, Situação. */
	public static Object[][] agendamentosDoCliente(String cliente) {
		List<Object[]> r = new ArrayList<Object[]>();
		for (Object[] a : AGENDAMENTOS_INICIAIS)
			if (a[1].equals(cliente)) r.add(new Object[] {a[0], a[3], a[2], a[4], a[5], a[6], a[7]});
		return r.toArray(new Object[0][]);
	}

	/** Agenda de um barbeiro: ID, Data, Horário, Cliente, Serviço, Duração, Situação. */
	public static Object[][] agendaDoBarbeiro(String barbeiro) {
		List<Object[]> r = new ArrayList<Object[]>();
		for (Object[] a : AGENDAMENTOS_INICIAIS)
			if (a[2].equals(barbeiro)) r.add(new Object[] {a[0], a[4], a[5], a[1], a[3], a[6], a[7]});
		return r.toArray(new Object[0][]);
	}

	/** Pagamentos de um cliente: ID, Vínculo, Valor, Data, Forma, Situação. */
	public static Object[][] pagamentosDoCliente(String cliente) {
		List<Object[]> r = new ArrayList<Object[]>();
		for (Object[] p : PAGAMENTOS)
			if (p[1].equals(cliente)) r.add(new Object[] {p[0], p[2], p[3], p[4], p[5], p[6]});
		return r.toArray(new Object[0][]);
	}

	/** Histórico de atendimentos de um cliente: ID, Realização, Serviço, Barbeiro, Situação, Observações. */
	public static Object[][] historicoDoCliente(String cliente) {
		List<Object[]> r = new ArrayList<Object[]>();
		for (Object[] a : ATENDIMENTOS)
			if (a[2].equals(cliente)) r.add(new Object[] {a[0], a[5], a[4], a[3], a[6], a[7]});
		return r.toArray(new Object[0][]);
	}

	/** Histórico de atendimentos de um barbeiro: ID, Agendamento, Cliente, Serviço, Realização, Situação, Observações. */
	public static Object[][] atendimentosDoBarbeiro(String barbeiro) {
		List<Object[]> r = new ArrayList<Object[]>();
		for (Object[] a : ATENDIMENTOS)
			if (a[3].equals(barbeiro)) r.add(new Object[] {a[0], a[1], a[2], a[4], a[5], a[6], a[7]});
		return r.toArray(new Object[0][]);
	}

	/** Planos com a lista de serviços incluídos (para a visão do cliente). */
	public static Object[][] planosComServicos() {
		Object[][] r = new Object[PLANOS.length][];
		for (int i = 0; i < PLANOS.length; i++) {
			StringBuilder sb = new StringBuilder();
			for (Object[] ps : PLANO_SERVICO)
				if (ps[0].equals(PLANOS[i][1])) {
					if (sb.length() > 0) sb.append("; ");
					sb.append(ps[1]).append(" (").append(ps[2]).append(")");
				}
			r[i] = new Object[] {PLANOS[i][0], PLANOS[i][1], PLANOS[i][3], PLANOS[i][4], sb.toString()};
		}
		return r;
	}

	public static int contar(DefaultTableModel m, int coluna, String valor) {
		int n = 0;
		for (int i = 0; i < m.getRowCount(); i++) if (valor.equals(String.valueOf(m.getValueAt(i, coluna)))) n++;
		return n;
	}

	public static int contar(Object[][] linhas, int coluna, String valor) {
		int n = 0;
		for (Object[] l : linhas) if (valor.equals(String.valueOf(l[coluna]))) n++;
		return n;
	}
}
