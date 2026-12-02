# Barbearia dos Parças — telas (WindowBuilder)

Todas as telas novas são classes Swing com layout absoluto (`setBounds`), o mesmo estilo do seu projeto, e abrem na aba **Design** do WindowBuilder (clique direito no arquivo > Open With > WindowBuilder Editor).

## Estrutura
| Ator | Janela (JFrame) | Painéis (JPanel, um por seção) |
|---|---|---|
| Cliente | `JanelaCliente.AreaCliente` | `PnlInicio`, `PnlMeusDados`, `PnlPlanosServicos`, `PnlAssinatura`, `PnlPagamentos`, `PnlAgendamentos`, `PnlHistorico` |
| Barbeiro | `JanelaBarbeiro.AreaBarbeiro` | `PnlAgenda`, `PnlRegistrarAtendimento`, `PnlHistorico` |
| Gerente | `JanelaGerente.AreaGerente` | `PnlPainel`, `PnlClientes`, `PnlBarbeiros`, `PnlServicos`, `PnlPlanos` (abas: `PnlPlanosLista` e `PnlPlanoServicos`), `PnlAssinaturas`, `PnlAgendamentos`, `PnlPagamentos`, `PnlAtendimentos` |

A janela tem o menu lateral e um `CardLayout`; cada painel é editado separadamente (1048 x 760 px).

## Componentes próprios (pacote `ui`)
Para manter o visual igual sem depender de bibliotecas, criei componentes que aparecem normalmente no WindowBuilder (use *Choose component* na paleta, ou System > Project):
`BotaoArredondado` (cor = propriedade *background*), `CampoTexto` (propriedade *dica* = placeholder), `Cartao` (painel branco com borda), `TabelaPadrao` (cabeçalho escuro, linhas alternadas, cores de situação) e `ItemMenu` (menu lateral).
Tabelas usam `DefaultTableModel` comum: você edita colunas e linhas de exemplo pelo WindowBuilder.

## Lógica fora do desenho
Cada painel termina com `configurar()`, que liga tabela, campos e botões ao `ui.ControladorCrud` (selecionar linha preenche o formulário, Novo, Salvar, ações de situação, busca e filtro). Assim o WindowBuilder não se confunde e você só mexe em `configurar()` para ligar o banco. As regras do minimundo ficam em `ui.Regras` (conflito de horário do barbeiro, datas, valores, atendimento vinculado ao agendamento).

## Como ver
- Sem login: execute `ui.Demo` (argumentos `cliente`, `barbeiro`, `gerente` ou `todos`).
- Pelo fluxo: `JanelaDeLogin.Janela_login`. Provisório: usuário começando com `gerente` abre o gerente, `barbeiro` abre o barbeiro, outro abre o cliente. Os botões de `JanelaCliente.Principal` abrem a área do cliente na seção certa (`area.irPara(AreaCliente.PAGAMENTOS)`).
- Imagens em `docs/previa/`.

## Observações
- Dados são fictícios e ficam em memória (`ui.DadosExemplo`). Para o banco, troque os dados de `configurar()`/`DadosExemplo` por DAOs.
- Janela com tamanho fixo (1296 x 799 externo). Se o seu Windows usar bordas de outro tamanho, ajuste `setBounds` da janela.
- Expediente de 09:00 às 19:00 (suposição minha) está em `Regras`.
- Se aparecerem acentos quebrados no Eclipse: Project > Properties > Resource > Text file encoding = UTF-8.
