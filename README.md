# BlackBattleship

Projeto da **ficha laboratorial nº 5** de Engenharia de Software (ISCTE-IUL, 2026/2027):
testes de caixa-preta / aceitação da aplicação web [Battleship do papergames.io](https://papergames.io/en/battleship)
com Selenium WebDriver, Selenide e Allure Report, seguindo o padrão Page Object Model.

Link do video:https://youtu.be/cJH4DNfD9ag
## Grupo

| Número | Nome | GitHub |
|---|---|---|
| 129880 | Pedro Pereira | [LEI-129880](https://github.com/LEI-129880) |
| 129890 | Rafael Balão | [LEI-129890](https://github.com/LEI-129890) |

## Product Backlog

User stories (Scrum) do jogo [Battleship do papergames.io](https://papergames.io/en/battleship), criadas a partir da consulta direta das suas páginas.

| ID | User story | Critérios de aceitação |
|---|---|---|
| US1 | Como **visitante**, quero escolher um *nickname*, para poder jogar sem criar conta. | Ao escolher "Play vs robot" pela primeira vez aparece a janela "Who are you?"; depois de "Continue" o *nickname* aparece no jogo. |
| US2 | Como **visitante**, quero aceitar ou recusar o consentimento de dados pessoais, para controlar a minha privacidade. | A janela de consentimento tem os botões "Consent", "Do not consent" e "Manage options"; depois de escolher, a janela fecha. |
| US3 | Como **jogador**, quero jogar contra um robot, para poder praticar a qualquer hora. | "Play vs robot" abre uma sala de jogo com o meu tabuleiro e o do adversário (10x10). |
| US4 | Como **jogador**, quero disparar sobre uma casa do tabuleiro do adversário, para saber se acertei num navio. | Depois do disparo, a casa mostra fogo (acerto) ou água (falhanço). Quem acerta volta a jogar. |
| US5 | Como **jogador**, quero usar o míssil grande, para atingir uma cruz de 5 casas de uma só vez. | Começo com 2 mísseis grandes; ao usar um, o contador desce para 1 e as 5 casas da cruz ficam marcadas. |
| US6 | Como **jogador**, quero enviar mensagens no chat durante o jogo, para comunicar com o adversário. | A mensagem enviada aparece no chat como mensagem minha. |
| US7 | Como **jogador**, quero desistir de um jogo, para sair quando quiser. | "Abort game"/"Resign" pede confirmação ("Are you sure you want to continue?"); ao confirmar, volto à página do jogo. |
| US8 | Como **jogador**, quero convidar um amigo através de um link, para jogarmos os dois. | "Play with a friend" mostra "Share this link with a friend", com um link para a sala e um código QR. |
| US9 | Como **jogador**, quero ser emparelhado online com um jogador aleatório, para jogar contra pessoas reais. | "Play online" procura um adversário e inicia o jogo quando o encontra. |
| US10 | Como **organizador**, quero criar um torneio privado de Battleship, para competir com o meu grupo. | "Create tournament" abre o formulário de criação de torneio para o jogo Battleships. |
| US11 | Como **jogador**, quero consultar a classificação diária e o ranking geral, para comparar o meu desempenho. | A página principal mostra o top diário, o tempo até ao fim e o ranking dos últimos 30 dias. |
| US12 | Como **jogador**, quero consultar o meu histórico de jogos, para rever os resultados anteriores. | "History" lista os jogos anteriores do jogador. |
| US13 | Como **visitante**, quero ler as regras e as armas do jogo, para perceber como se joga. | A página principal descreve as regras, os 5 navios e as armas (míssil simples, míssil grande, chuva de mísseis, míssil nuclear). |
| US14 | Como **jogador**, quero apanhar presentes no tabuleiro, para ganhar armas extra. | Ao acertar num presente, a arma correspondente fica disponível e o seu contador aumenta. |

## Estrutura

- `src/main/java` – Page Object Classes
- `src/test/java` – Page Test Classes (JUnit)
- `reports/` – relatórios de execução dos testes
