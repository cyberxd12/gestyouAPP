# GestYou

- Aluno: Luiz Felipe Amorim Santos
- Turma: G101662
- Tema: gestão de contas

App Android em Java e XML para cadastrar, listar, editar e excluir contas, com os dados salvos em SQLite.

## Requisitos

- RF01: O app deve permitir cadastrar uma conta com descrição e valor.
- RF02: O app deve exigir a descrição da conta.
- RF03: O app deve aceitar apenas valor numérico maior que zero.
- RF04: O app deve listar todas as contas cadastradas.
- RF05: O app deve permitir editar a descrição e o valor de uma conta.
- RF06: O app deve pedir confirmação antes de excluir uma conta.
- RF07: O app deve manter as contas salvas depois de girar a tela e de fechar o app.

## Matriz de rastreabilidade

| Requisito | Classe | Teste |
|---|---|---|
| RF01 | ContasValidador, contasDao, MainActivity | rf01_dadosValidos_devolveValor |
| RF02 | ContasValidador | rf02_descricaoVazia_lancaExcecao |
| RF03 | ContasValidador | rf03_valorZero_lancaExcecao, rf03_valorUmCentavo_passa |
| RF04 | contasDao, ContaAdapter, contasLista | manual |
| RF05 | contasDao, editarConta | manual |
| RF06 | contasLista, contasDao | manual |
| RF07 | DbHelper, contasLista | manual |

Os testes estão em `app/src/test/java/com/example/gestyouapp/ContaValidadorTest.java`.

## Como rodar

1. Clone o repositório e abra a pasta no Android Studio.
2. Aguarde o Gradle sincronizar.
3. Escolha um emulador e clique em Run.

Para instalar direto no celular, baixe o APK na seção Releases do repositório.

Para rodar os testes, clique com o botão direito em `ContaValidadorTest` e escolha Run.

## Telas
<img width="310" height="685" alt="Captura de tela 2026-12-13 212831" src="https://github.com/user-attachments/assets/62def47e-bebd-4091-afb1-a0d890d74a92" />
<img width="310" height="690" alt="Captura de tela 2026-12-13 212907" src="https://github.com/user-attachments/assets/216a0b99-76a5-4c9a-bdbc-b03ebc53b728" />
<img width="308" height="688" alt="Captura de tela 2026-12-13 212921" src="https://github.com/user-attachments/assets/8e7b8872-af96-4911-8acf-51d4b24648be" />

## Defeito corrigido com o depurador
<img width="1880" height="997" alt="Captura de tela 2026-12-13 223000" src="https://github.com/user-attachments/assets/fab93829-85c4-4baa-a862-ba4943d8e99c" />

- Sintoma: ao confirmar a exclusão, aparecia "Conta excluída", mas a conta continuava na lista. Ela só sumia ao sair da tela e voltar.
- Onde estava o problema: no método `excluir` da `contasLista`. Com um breakpoint na linha `dao.excluir(c.getId())`, o Database Inspector mostrou que a conta já tinha saído da tabela, mas no painel Variables a lista `dados` do adapter ainda tinha a conta. A tela não recarregava a lista depois de excluir.
- Correção: chamar `carregar()` logo depois de `dao.excluir(c.getId())`, para buscar a lista de novo no banco e atualizar o adapter.
