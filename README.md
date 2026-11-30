# Atelier Gastronomia 24S

**Atelier Gastronomia 24S** é um aplicativo Android de **curso profissional de gastronomia autoguiado em 24 semanas**. Ele une a metodologia da formação profissional suíça (Chefkoch / Hotel & Gastro formation, os 23 clássicos cantonais Swissmilk) aos tratados clássicos franceses, às cozinhas regionais (Itália, Brasil e mundo), à confeitaria científica, à nutrição e à gestão de cozinha.

O app funciona **100% offline** para todo o conteúdo do curso. A comunidade e o Chef Instrutor IA usam o Firebase, que é opcional.

| Atributo | Valor |
| :--- | :--- |
| Plataforma | Android (Kotlin + Jetpack Compose, Material 3) |
| Idioma | Português do Brasil (termos técnicos originais em DE/FR/IT) |
| Pacote | `com.aistudio.ateliergastronomia.v4kxmp` |
| Versão | 4.0 (versionCode 5) |
| Android suportado | 7.0 (API 24) ou superior · `targetSdk` 36 · `compileSdk` 37 |
| Moeda | Real (R$); MWST 8% suíço mantido como referência didática |
| Conteúdo offline | 24 semanas · 45 receitas · 60 flashcards · 6 brochuras · 5 episódios de áudio |

---

## 1. Proposta pedagógica

### 1.1 Estrutura do curso

O curso tem **24 semanas em 4 ciclos de 6 semanas**. Cada semana traz tópicos teóricos, receitas práticas, flashcards, brochuras de apoio e o foco da Ficha Técnica MEP.

| Ciclo | Semanas | Tema |
| :---: | :---: | :--- |
| 1 | S01–S06 | Alicerces da Cozinha e Segurança: mise en place (AVOR), higiene, cortes, fundos, molhos-mãe, métodos de cocção e garde manger |
| 2 | S07–S12 | Calor, Emulsões e Tradição Suíça: Maillard e Rösti, Zürcher Geschnetzeltes, fondue, cozinha alpina e dos Grisões, especiarias |
| 3 | S13–S18 | Panificação, Confeitaria e Técnicas Especiais: glúten e levain, massas laminadas, tortas, caldas e merengues, sous-vide, cozinha brasileira |
| 4 | S19–S24 | Bebidas, Nutrição, Finanças e Liderança: análise sensorial, vinhos/café/coquetelaria, cálculo de preço (Fachrechnung), contabilidade gerencial, nutrição e liderança |

### 1.2 Os 6 eixos da Biblioteca Didática

1. Técnicas Culinárias, Fundamentos & AVOR
2. Cozinhas Regionais, Patrimônio & os 23 Clássicos Swissmilk
3. Panificação, Fermentação & Confeitaria de Precisão
4. Ciência dos Alimentos & Segurança Sanitária
5. Bebidas, Sensorialidade, Enologia & Bar
6. Gestão, Cálculo de Preço (Fachrechnung), Nutrição & Liderança (edição v4, valores em R$)

### 1.3 Bloco de estudo de 80 minutos

Cada sessão segue 5 fases cronometradas: **Conceito (10 min) → Visualização (20 min) → Aplicação (30 min) → Treino (15 min) → Síntese (5 min)**.

### 1.4 Conclusão da semana

O aluno conclui formalmente uma semana quando cumpre os **4 critérios**:

| Critério | Regra |
| :--- | :--- |
| Bloco de estudo de 80 min | Pelo menos **60 minutos efetivamente cronometrados**; pular fases não conta tempo |
| Ficha Técnica MEP concluída | Ficha da semana (ou de uma receita dela) salva com o **Bloco 8 (autoavaliação)** preenchido |
| Flashcards da semana | Todos os cartões SM-2 da semana revisados ao menos uma vez |
| Autoavaliação de bancada | Notas e reflexões (Selbstkontrolle) registradas |

Cada ciclo também tem **entregáveis de portfólio**, marcados numa lista no Painel. O app registra a **data de início** e calcula a semana em que o aluno estaria pelo calendário. A semana em foco fica salva entre as sessões.

---

## 2. Funcionalidades por aba

A navegação principal tem 6 abas: barra inferior no celular, trilho lateral no tablet. O Painel é sempre a tela base; o botão Voltar de qualquer aba retorna a ele.

### 2.1 Painel (Curso)

- **Meu progresso no curso:** semanas concluídas (x/24), data de início com seletor, semana do calendário e atalhos para a próxima semana pendente.
- **Critérios da semana**, com atalhos para a receita, a revisão SM-2 e a autoavaliação, e o botão "Concluir semana" (que pode ser desfeito com "Reabrir").
- **Entregáveis do ciclo**, em lista para marcar.
- **Linha do tempo:** 4 ciclos × 6 semanas, com ✓ nas semanas concluídas.
- **Bloco de estudo de 80 min** com cronômetro, avanço de fase e reinício.
- **Narração da aula** em pt-BR (TTS) e player dos episódios de podcast offline.
- **Receitas da semana** (selos Swissmilk/cantão e Chefkoch) e galeria de fotos da semana.
- **Atalhos para os 6 eixos** da Biblioteca Didática.

### 2.2 Aula & Atlas

Sub-abas:
- **Aula (80 min):** roteiro das 5 fases da semana.
- **Cortes Clássicos (12):** Brunoise, Jardinière, Macédoine, Julienne e outros, com dimensões e lâminas.
- **Bateria & Cutelaria:** panelas e facas em português, alemão e francês.
- **Cortes Bovinos (A–H):** os 8 grandes cortes suíços e as técnicas ideais para cada um.
- **Atlas Cultural:**
  - Itália (Marcella Hazan);
  - Brasil (5 regiões);
  - Mundo (7 refogados aromáticos e 9 misturas de especiarias).
- **Biblioteca Didática (6 eixos):** leitura no app, com tabelas, destaques, flashcards, bibliografia, busca global e filtro "só a semana atual".
- **Clássicos Swissmilk (23):** filtráveis por cantão.
- **Cartões SM-2 (60):** repetição espaçada com notas de 0 a 5 e filtro por eixo.

### 2.3 Receitas & MEP

- **Receita & Escala:** 45 receitas filtráveis por trilha (`base_global`, `swissmilk_23`, `chefkoch_step_by_step`), seletor de porções e alerta de utensílios faltantes conforme o inventário.
- **Modo Cozinha** (tela sempre ligada, uso com pouco toque):
  - passo a passo com alertas técnicos de calor e de bateria. Exemplos: o teto de 175 °C contra acrilamida, frigideira antiaderente para vegetais ricos em vitamina C e a fervura que inativa a alfa-amilase;
  - **cronômetros paralelos** por passo;
  - **SOS para o Chef IA**.
- **Ficha Técnica MEP (8 blocos):**
  - identificação e escala;
  - insumos com `PB = PL × FC`;
  - bateria e cutelaria;
  - pré-preparo e cortes;
  - fluxo térmico e PCC;
  - empratamento;
  - higiene e alergênicos;
  - autoavaliação (Selbstkontrolle).

  A ficha calcula custo, preço e quebra térmica. Aceita foto da criação (câmera ou galeria), exportação em Markdown e o exemplo oficial Zürcher Geschnetzeltes + Berner Rösti.

### 2.4 Compras & Equipamentos

- **Compras & Estoque PVPS:** lista consolidada da semana (`PB = PL × FC`) com multiplicador de porções, agrupada por setor. Inclui marcação de "comprado" e datas de lote e validade (PVPS/PEPS). Gerar a lista de novo **preserva** as marcações já feitas.
- **Bateria & Cutelaria (4 níveis):** inventário de 37 itens (kits por ciclo), com destaque para o que a semana exige e o aluno ainda não tem.

### 2.5 Gestão & Calculadoras

- **Evolução de custos MEP:** gráfico semanal de CMV de lote × Prime-Cost, com curva acumulada, pico e variação.
- **Autoavaliação & Cópia:**
  - notas de 1 a 5 (mise en place, técnica, higiene/PCC, sensorial), aprendizados e pontos abertos;
  - **backup e restauração em JSON**;
  - exportação do *Dossier Lernreflexion* em Markdown.
- **Calculadoras v5 (a–f):**
  - perdas em cascata;
  - precificação (CMV, Prime-Cost, BE1/BE2, preço líquido e de cardápio);
  - ponto de equilíbrio e nota suíça de 1 a 6;
  - salmoura sous-vide;
  - simulador de massa folhada;
  - gelatina e hidrocoloides.
- **Nutrição:** amido 80/20, meta de ≥ 30 g/dia de fibras e equivalências para 10 g de fibra.
- **Brigada:** os 13 postos da brigada clássica e 3 organogramas.

### 2.6 Comunidade & Chef IA *(requer Firebase)*

- **Mural Comunitário:**
  - publicações públicas dos alunos, com filtros (ciclo, eixo, semana, material, cantão, Swissmilk, Chefkoch) e ordenação;
  - curtidas, comentários com sugestões rápidas de feedback e cartão PNG para compartilhar;
  - exibição paginada, 10 publicações por vez.
- **Meu Portfólio:** publicações privadas e públicas do aluno.
- **Registrar + Chef IA:** foto da produção, com avaliação visual estruturada pelo Chef IA (2 elogios, 1 correção, auditoria técnica e nota estimada de 1 a 6).
- **Tutor Chef IA:** chat com respostas em streaming, focado em diagnóstico de falhas, cálculo de preço, nutrição e brigada.
- **Perfil & Conta.**

> O login está temporariamente desativado (modo de teste). Sem login, a comunidade não abre os fluxos do Firestore e as fotos das fichas ficam só no aparelho.

---

## 3. Recursos transversais

| Recurso | Descrição |
| :--- | :--- |
| **Timers resistentes** | Bloco de estudo e cronômetros da cozinha são salvos com **prazo final**: continuam corretos com o app fechado, alarmes do sistema disparam notificações com som, e tudo é reagendado após reiniciar o aparelho. Enquanto há timer rodando, uma notificação mostra a contagem regressiva. |
| **Notificações com atalho** | O alerta de um cronômetro da cozinha abre direto a aba Receitas; o do bloco de estudo abre o Painel. |
| **Áudio offline** | 5 episódios de podcast (visão geral + 1 por ciclo), com posição salva, velocidade de 0,75× a 1,75× e pausa automática em ligações. Também há narração das aulas e brochuras por TTS em pt-BR. |
| **Câmera** | Captura via CameraX, com compressão e miniatura. Fotos órfãs são limpas automaticamente depois de 24 h. |
| **Backup** | Backup automático do Android do banco e das preferências (sem fotos, para respeitar a cota de 25 MB). Na transferência entre aparelhos, as fotos também vão. Há ainda o backup manual em JSON. |
| **Acessibilidade** | Botões com altura mínima de toque que crescem com fontes grandes, rótulos e *roles* para o TalkBack e textos com reticências. Testado com fonte em 200%. |
| **Modo local** | Sem `google-services.json` o app abre normalmente; Chef IA e comunidade aparecem como indisponíveis. |

---

## 4. Fórmulas e regras técnicas

| Cálculo | Fórmula / regra |
| :--- | :--- |
| Peso bruto de compra | `PB = PL × FC`, com `FC = 1 / (1 − apara)` |
| Perdas em cascata | `Compra = Porção ÷ [(1 − p₁) × … × (1 − pₙ)]`; percentuais nunca são somados |
| Preço líquido (BVP) | `CMV ÷ meta de CMV%` (meta limitada a 10–85%) |
| Preço de cardápio (EVP) | `BVP × (1 + 8%)` (MWST como referência suíça) |
| Prime-Cost / BE1 / BE2 | `CMV + mão de obra` · `BVP − CMV` · `BVP − Prime-Cost − custos indiretos` |
| Ponto de equilíbrio | `x = Kf ÷ (p − kv)`, arredondado para cima |
| Nota suíça | `(pontos ÷ máximo) × 5 + 1`, arredondada a décimos, entre 1 e 6 |
| Repetição espaçada | SuperMemo SM-2: intervalos de 1 → 6 → intervalo × EF; EF mínimo 1,3; nota < 3 reinicia |
| Salmoura sous-vide | 5–10% (50–100 g/L); 10 min para peixes, 3–4 h para carnes; banho 0,5–1 °C acima do centro |
| Gelatina | 1 envelope (12 g) = 6 folhas; 1 colher de chá = 1 folha; hidratação em 5× água |

---

## 5. Conteúdo e dados

- **`curso-24-semanas-dados-v4.json`:** 4 ciclos, 24 semanas, 45 receitas (23 Swissmilk, 10 Chefkoch, 12 base e mundo), 60 flashcards, 4 kits com 37 equipamentos, rubricas e referências técnicas.
- **`brochuras-didaticas-app.json`:** os 6 eixos da Biblioteca Didática, com seções, tabelas, destaques, flashcards e bibliografia.
- **Áudios:** 5 episódios `.m4a` (~67 MB), empacotados no app.
- **Fontes:** a pasta `public/assets/aistudio` reúne os uploads do AI Studio. Só os JSONs e os áudios entram no APK; PDFs, especificações e imagens ficam de fora.

O conteúdo é carregado em segundo plano na abertura do app, e testes de integridade conferem as referências entre semanas, receitas, flashcards, brochuras e equipamentos.

---

## 6. Arquitetura técnica

| Camada | Tecnologias e decisões |
| :--- | :--- |
| UI | Jetpack Compose, Material 3 (Compose BOM 2026.11.01), layout adaptativo celular/tablet, edge-to-edge |
| Navegação | **Navigation 3**: rotas tipadas (`AppRoute`), pilha salva entre recriações, deep links internos |
| Estado | 5 ViewModels por funcionalidade (`CourseViewModel`, `KitchenViewModel`, `PantryViewModel`, `AssessmentViewModel`, `AppShellViewModel`), mais os de comunidade e áudio |
| Injeção de dependências | `AppContainer` manual (um por processo), `CourseSession` (semana em foco compartilhada) e `UserMessages` (canal único de avisos) |
| Dados locais | **Room v6**, com schema exportado em `app/schemas` e migrações testadas (3→4→5→6) |
| Timers | `TimerCoordinator` + `AlarmManager` + `TimerSyncReceiver` (alarme, boot, atualização do app) |
| Nuvem *(opcional)* | Firebase Firestore (comunidade), Firebase AI Logic (Gemini; modelo via **Remote Config**, padrão `gemini-3.8-flash`), App Check (debug / **Play Integrity** em release) |
| Mídia | CameraX, MediaPlayer (preparo fora da thread principal), TextToSpeech |

### 6.1 Tabelas do banco local (Room v6)

| Tabela | Conteúdo |
| :--- | :--- |
| `course_progress` | Data de início e semana em foco |
| `week_completions` | Semanas concluídas e data |
| `cycle_deliverable_checks` | Entregáveis de portfólio por ciclo |
| `study_timer_state` | Bloco de 80 min por semana (fase, prazo, tempo cronometrado, blocos concluídos) |
| `kitchen_timers` | Cronômetros paralelos do Modo Cozinha |
| `sm2_progress` | Estado SM-2 de cada flashcard |
| `mep_sheets` / `mep_ingredient_lines` | Fichas Técnicas (8 blocos) e linhas de insumos |
| `shopping_fifo_items` | Lista de compras e despensa PVPS |
| `equipment_owned` | Inventário de equipamentos |
| `self_evaluations` | Autoavaliações semanais |

### 6.2 Organização do código

```
app/src/main/java/com/example/
├── core/        audio, di, firebase, media, session, timers
├── data/        ai (Chef IA), curriculum (JSONs do curso), local (Room), remote (Firestore)
├── domain/      calculators, model, progress
└── ui/          components, navigation, screens, theme, viewmodel
```

---

## 7. Permissões

| Permissão | Uso |
| :--- | :--- |
| `INTERNET` | Comunidade e Chef IA (Firebase) |
| `CAMERA` | Fotos das produções e das fichas |
| `POST_NOTIFICATIONS` | Alertas dos cronômetros (pedida no primeiro timer, Android 13+) |
| `SCHEDULE_EXACT_ALARM` | Alertas pontuais com a tela apagada; concedida pelo usuário. Sem ela, os alertas podem atrasar alguns minutos e o app avisa |
| `RECEIVE_BOOT_COMPLETED` | Reagendar os cronômetros após reiniciar o aparelho |

---

## 8. Como compilar e testar

**Pré-requisitos**
- `debug.keystore` na raiz do projeto (ignorado pelo git; senha `android`, alias `androiddebugkey`).
- *(Opcional)* `app/google-services.json` do projeto Firebase, para Chef IA e comunidade.

**Comandos**

```bash
./gradlew :app:assembleDebug          # APK em app/build/outputs/apk/debug/
./gradlew :app:testDebugUnitTest      # testes unitários, Robolectric e de interface (Compose)
```

> O repositório não inclui o script `gradlew`: use o Android Studio ou a distribuição do Gradle 9.3.1 instalada localmente.

**Testes.** São 95 testes, todos executados sem emulador:
- regras de progressão e de tempo;
- calculadoras e SM-2;
- migrações do banco e backup;
- integridade do conteúdo;
- ViewModels;
- navegação e deep link;
- interface do app inteiro: abertura, navegação, Modo Cozinha, recriação da tela e fonte grande.

Os testes do emulador do Firestore exigem a configuração do Firebase.

**Configuração no Firebase *(produção)***
- **App Check:** registrar o SHA-256 da chave de release em **Play Integrity**.
- **Remote Config:** parâmetro opcional `chef_ai_model`, para trocar o modelo do Chef IA (por exemplo, a família Gemini 4) sem publicar uma nova versão.

---

## 9. Estado atual e próximos passos

- ✅ Progressão do curso, timers resistentes, conteúdo offline otimizado, arquitetura por funcionalidade, Navigation 3, acessibilidade e cobertura de testes.
- ⏳ **Login e comunidade online:** reativar o Firebase Auth (Credential Manager) e migrar as fotos do Firestore (Base64) para o Cloud Storage. Previsto para depois do teste no aparelho.
- 💡 **Sugestões futuras:**
  - player com Media3 (controles na tela de bloqueio);
  - lembrete diário de estudo;
  - liberação opcional das semanas por calendário;
  - R8 ativado no release.
