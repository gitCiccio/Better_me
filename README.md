[200~# BetterMe

BetterMe è una piattaforma open source per monitorare la costanza nel tempo. Organizza i task quotidiani, registra l’umore e confronta i due andamenti per capire quanto spesso porti a termine ciò che hai pianificato e come ti senti in quelle giornate.

## Come funziona

Ogni giorno puoi pianificare i tuoi task, spuntarli man mano che li completi e registrare il tuo umore su una scala da 1 a 5. La dashboard mostra due grafici sulle stesse date: uno per la percentuale di task completati e uno per l’umore.

Se completi 3 task su 4 in una giornata con umore 1/5, vedrai entrambi i valori: **75% di completamento** e **umore 1/5**. I due indicatori rimangono separati. I giorni senza task pianificati sono esclusi dal calcolo della costanza e un umore non registrato lascia un vuoto nel grafico.

## Stato del progetto

BetterMe è in sviluppo. La prima versione sarà una demo con checklist, registrazione dell’umore e grafici degli ultimi 14 giorni. I dati della demo saranno salvati nel browser. In seguito saranno aggiunti il login e il salvataggio dei dati per account.

## Stack previsto

| Componente | Tecnologia |
| --- | --- |
| Frontend | Angular |
| API | Spring Boot |
| Database e migrazioni | PostgreSQL e Flyway |
| Autenticazione | Keycloak |
| Build, test e deploy del frontend | GitHub Actions |
| Hosting del frontend | Vercel |

## Licenza

Il progetto è distribuito con licenza [MIT](LICENSE).
