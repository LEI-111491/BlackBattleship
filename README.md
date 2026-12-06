# BlackBattleship

**Vídeo de demonstração:** https://youtu.be/A9_2mWJo4Uk

Projeto da Ficha laboratorial nº 5 de Engenharia de Software (2026/2027): testes de caixa-preta (aceitação) com Selenium WebDriver, Selenide e Allure Report, seguindo o padrão Page Object Model.

O sistema em teste é o jogo de batalha naval online em <https://papergames.io/en/battleship>.

## Grupo

| Nº de aluno | Nome | Utilizador GitHub |
|---|---|---|
| 111286 | Eduardo Fernandes | LEI-111286 |
| 111491 | Tomás Leal | LEI-111491 |
| 123275 | Gonçalo Silva | LEI-123275 |
| 129844 | Henrique Fernandes | LEI-129844 |

## Estrutura

- `src/main/java`: Page Object Classes (operações sobre os localizadores das páginas web).
- `src/test/java`: Page Test Classes (testes JUnit que usam as Page Object Classes).
- `reports/`: relatórios de execução dos testes (Allure Report).

## Product Backlog

Product Backlog (Scrum) do jogo de batalha naval online do papergames.io, construído a partir da consulta direta das suas páginas. Cada user story segue o formato *Como &lt;papel&gt;, quero &lt;objetivo&gt;, para &lt;benefício&gt;* e tem critérios de aceitação verificáveis por testes de caixa-preta.

Prioridade: **Alta** (essencial para jogar), **Média** (melhora a experiência), **Baixa** (complementar).

### Épico 1: Jogar uma partida

| ID | User story | Critérios de aceitação | Prioridade | Página |
|---|---|---|---|---|
| US1 | Como jogador, quero escolher um *nickname* antes de jogar, para ser identificado pelos adversários sem ter de criar conta. | O jogo pede um *nickname* antes de começar; o *nickname* escolhido aparece no ecrã da partida. | Alta | `/en/battleship` |
| US2 | Como jogador, quero jogar contra um robot, para poder jogar a qualquer momento sem depender de outra pessoa. | Existe a opção de jogar contra o robot; a partida começa sem ser preciso esperar por outro jogador. | Alta | `/en/battleship` |
| US3 | Como jogador, quero que os meus navios sejam posicionados automaticamente no tabuleiro, para poder começar a atacar de imediato. | O tabuleiro "Your boats" aparece com os navios do jogador já colocados; a mensagem "Attack your opponent!" indica que a partida começou. | Alta | `/en/battleship` || US4 | Como jogador, quero disparar sobre as células do tabuleiro adversário e ver o resultado de cada tiro, para saber se acertei num navio ou na água. | Clicar numa célula do tabuleiro adversário regista um tiro; a célula fica marcada como acerto ou falhanço. | Alta | `/en/battleship` |
| US5 | Como jogador, quero consultar as regras do jogo na página principal, para perceber as diferenças em relação à versão tradicional. | A página do jogo apresenta as instruções e regras; o texto inclui o objetivo do jogo e a forma de jogar. | Média | `/en/battleship` |

### Épico 2: Jogar com outras pessoas

| ID | User story | Critérios de aceitação | Prioridade | Página |
|---|---|---|---|---|
| US6 | Como jogador, quero criar um link de convite para uma partida, para jogar com um colega específico. | Existe a opção de jogar com um amigo; é gerado um link que pode ser copiado e partilhado. | Alta | `/en/battleship` |
| US7 | Como jogador, quero entrar numa partida online com um adversário aleatório, para jogar contra outras pessoas sem ter de convidar ninguém. | Existe a opção de jogar online; o jogo procura um adversário e mostra que está à espera. | Média | `/en/battleship` |
| US8 | Como jogador, quero trocar mensagens com outros jogadores no chat, para comunicar durante e fora das partidas. | A página do chat abre; existe um campo para escrever e enviar mensagens. | Baixa | `/en/chat` |
| US9 | Como jogador, quero gerir a minha lista de amigos, para encontrar facilmente as pessoas com quem costumo jogar. | A página de amigos abre e mostra a lista de amigos (ou a indicação de que está vazia ou de que é preciso iniciar sessão). | Baixa | `/en/friends` |

### Épico 3: Torneios e campeonatos

| ID | User story | Critérios de aceitação | Prioridade | Página |
|---|---|---|---|---|
| US10 | Como organizador, quero criar um torneio de batalha naval, para organizar um campeonato entre vários jogadores. | A página de criação de torneios abre com o jogo Battleships selecionado; existe um formulário para configurar o torneio. | Média | `/en/t/create-tournament?game=Battleships` |
| US11 | Como organizador, quero escolher o jogo e as definições do torneio, para adaptar o campeonato ao meu grupo. | O formulário permite escolher o jogo e preencher as definições (por exemplo, nome); os valores escolhidos ficam visíveis no formulário. | Média | `/en/t/create-tournament` |
| US12 | Como jogador, quero consultar os torneios em que participo, para acompanhar os campeonatos em curso. | A página "Os meus torneios" abre e mostra a lista de torneios (ou a indicação de que não há torneios). | Baixa | `/en/t/my-tournaments` |
| US13 | Como jogador, quero abrir a página de um torneio a partir de um link, para ver os participantes e a sua organização. | Abrir o link de um torneio mostra a página desse torneio com o respetivo nome e estado. | Baixa | `/en/t/<id>` |

### Épico 4: Histórico, conta e loja

| ID | User story | Critérios de aceitação | Prioridade | Página |
|---|---|---|---|---|
| US14 | Como jogador, quero consultar o histórico das minhas partidas de batalha naval, para acompanhar a minha evolução. | A página do histórico abre filtrada pelo jogo Battleships e mostra as partidas (ou a indicação de que não há partidas). | Média | `/en/match-history?gameType=Battleships` |
| US15 | Como jogador, quero comprar moedas virtuais na loja, para poder adquirir itens no jogo. | A página das moedas virtuais abre e mostra os pacotes disponíveis com o respetivo preço. | Baixa | `/en/shop/virtual-coins` |
| US16 | Como jogador, quero escolher um avatar na loja, para personalizar o meu perfil. | A página de avatares abre e mostra os avatares disponíveis. | Baixa | `/en/shop/avatars` |
| US17 | Como jogador, quero comprar emojis na loja, para reagir durante as partidas. | A página de emojis abre e mostra os emojis disponíveis. | Baixa | `/en/shop/emojis` |
| US18 | Como jogador frequente, quero consultar as vantagens da subscrição Plus, para decidir se vale a pena subscrever. | A página de preços do Plus abre e mostra as vantagens e o preço da subscrição. | Baixa | `/en/pricing/plus` |

### Épico 5: Navegação e informação

| ID | User story | Critérios de aceitação | Prioridade | Página |
|---|---|---|---|---|
| US19 | Como visitante, quero navegar da página inicial para o jogo de batalha naval, para começar a jogar rapidamente. | A página inicial mostra a lista de jogos; clicar em Battleship abre a página do jogo. | Alta | `/en/` |
| US20 | Como visitante, quero mudar de jogo a partir do menu, para experimentar outros jogos da plataforma. | O menu de jogos lista outros jogos (por exemplo, Tic-Tac-Toe, Connect 4, Chess); clicar num deles abre a página respetiva. | Baixa | `/en/` |
| US21 | Como jogador, quero consultar os guias dos jogos, para aprender estratégias e regras detalhadas. | A página dos guias abre e inclui o guia da batalha naval. | Baixa | `/docs/game-guides/` |
| US22 | Como jogador, quero consultar o registo de alterações da plataforma, para conhecer as novidades e correções. | A página do changelog abre e mostra entradas com data. | Baixa | `/en/changelog` |
| US23 | Como visitante, quero consultar os termos e a política de privacidade, para saber como os meus dados são tratados. | As páginas dos termos e condições e da política de privacidade abrem a partir do rodapé. | Baixa | `/en/blog/terms-conditions`, `/en/blog/privacy-policy` |
| US24 | Como visitante, quero aceder às redes sociais e à app móvel da plataforma, para acompanhar as novidades e jogar no telemóvel. | O rodapé tem links para o Discord, YouTube, Instagram e para as lojas de apps (Google Play e App Store). | Baixa | `/en/` (rodapé) |
