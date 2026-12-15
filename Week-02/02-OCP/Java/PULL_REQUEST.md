# Refaktorim OCP – Planet tarifore (Java) · dega `refactor/ocp`

## 1. Gjendja fillestare
`PricingService.price` vendos vetë për çdo plan me një varg `if`-esh. Për një emër të panjohur
nuk përputhet asnjë `if` dhe ekzekutohet rreshti i fundit `return fee;`, pra pa zbritje.
Prandaj parashikimi për STAFF para refaktorimit ishte **10 000**.

## 2. Testi STAFF para refaktorimit
Me hyrje 10 000 dhe pritje 7 500, kodi i vjetër jep **10 000**. "STAFF" nuk njihet nga asnjë
degëzim dhe bie te rasti i paracaktuar. Testi dështonte, ashtu siç pritej.

## 3. Refaktorimi
Formulat u ndanë nga mekanizmi që zgjedh tarifën:

| Skedari | Roli |
|---|---|
| `PricingRule` | Kontrata e përbashkët: `int apply(int fee)` |
| `PercentageDiscount` | Formula e ripërdorshme e zbritjes në përqindje (pjesa thyesore hiqet në fund) |
| `PricingService` | Mekanizmi: një `Map<String, PricingRule>`; `price()` gjen rregullin sipas emrit, ose "pa zbritje" për emër të panjohur |
| `PricingPlans` | Konfigurimi: regjistron STANDARD, STUDENT, PROFESSOR, ALUMNI dhe pastaj **STAFF (25%)** |

`price()` nuk ka më asnjë degëzim sipas emrit të planit. `ReservationService` nuk llogarit çmime:
merr një `PricingService` (nga konstruktori i paracaktuar ose i injektuar) dhe vetëm e thërret.
Kontrata publike mbeti e njëjtë (`new PricingService()`, `price(plan, fee)`,
`new ReservationService(course)`).

## 4. Verifikimi
- STAFF: 10 000 → 7 500 dhe 12 345 → **9 258**.
- Kurs i ri me një vend: një punonjës (STAFF) rezervon → `CONFIRMED`, çmimi i ruajtur 7 500,
  pagesa `[7500]`, mesazhi `"..., Java Advanced u konfirmua për 75,00 €"`.
- Provat e Vullnetit (STUDENT → CONFIRMED, 9 000) dhe të Benit (FULL, pa pagesë) kalojnë si më parë.
- Të gjitha testet ekzistuese u ruajtën. Një test shtesë (`FLAT_50`) tregon se një formulë krejt e re
  kërkon vetëm një implementim dhe `register(...)`, pa prekur `PricingService`.

## 5. Ku do të shtohej nesër një plan tjetër?
Vetëm te `PricingPlans.registerDefaults` (një rresht `register(...)`). Nëse formula nuk është
përqindje, shtohet një klasë e re që implementon `PricingRule`, plus testet përkatëse.

**Metodat që mbeten të pandryshuara:** `PricingService.price`, `PricingService.register`,
`ReservationService.reserve` dhe `PercentageDiscount.apply`.

**Pse nuk mjafton zhvendosja e kushteve në një klasë tjetër?** Nëse `if`-et thjesht kalojnë në një
klasë tjetër (p.sh. `PlanSelector`), problemi mbetet i njëjtë. Çdo plan i ri kërkon përsëri
ndryshimin e asaj metode, kështu që klasa nuk është "e mbyllur për ndryshime". Ndryshon vetëm vendi
i shkeljes. Zgjidhja vjen nga abstraksioni (`PricingRule`) dhe regjistrimi i formulave. Mekanizmi
i zgjedhjes nuk di asgjë për planet konkrete. Sjellja e re shtohet me kod të ri, jo duke ndryshuar
kodin ekzistues.

## Ekzekutimi
```bash
cd Week-02/02-OCP/Java
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
java -cp out PricingTest
java -cp out ReservationTest
```
Skedarët e kompajluar (`out/`) nuk përfshihen në commit.
