# Refaktorim SRP – Rezervimi i një vendi në kurs (Java)

## 1. Çfarë vërteton lista e pagesave për kërkesën e Benit
Pas dy kërkesave lista e pagesave është `[9000]`. Pra ka vetëm një pagesë, atë të Vullnetit (STUDENT, 90 €).
Kjo vërteton se Beni nuk u faturua: kontrolli i kapacitetit ndodh **para** pagesës, dhe kur kursi
është plot shërbimi kthen `FULL` pa prekur pagesat, rezervimet apo njoftimet.

## 2. Rreshtat që ndryshojnë për secilën kërkesë (në shërbimin fillestar)
- **Financat (formula e zbritjes):** rreshti që llogaritte `total` sipas planit
  (`STUDENT` → `fee * 90 / 100`, përndryshe `fee`).
- **Sekretaria (teksti i konfirmimit):** rreshtat që formatonin çmimin në euro (`"%d,%02d €"`)
  dhe ndërtonin mesazhin `"<emri>, <kursi> u konfirmua për <çmimi>"`.

Të dyja ndryshimet prekin të njëjtën metodë `reserve`, edhe pse kanë arsye dhe aktorë të ndryshëm.
Kjo është shkelja e SRP.

## 3. Refaktorimi
Vendimet që ndryshojnë për të njëjtën arsye u grupuan në komponentë të veçantë:

| Komponenti | Përgjegjësia | Kush e kërkon ndryshimin |
|---|---|---|
| `Pricing` | Formula e çmimit sipas planit | Financat |
| `ConfirmationNotifier` | Teksti dhe formatimi i konfirmimit | Sekretaria |
| `SeatInventory` | A ka vend / zënia e vendit | Rregullat e kapacitetit |
| `PaymentGateway` | Regjistrimi i pagesës (listë lokale) | Pagesat |
| `MemoryStore` | Ruajtja e rezervimit | Ruajtja e të dhënave |
| `ReservationService` | Vetëm rendi i hapave | – |

Kontrata publike mbeti e njëjtë: `new ReservationService(course)`, `reserve(student)` që kthen
`"CONFIRMED"` ose `"FULL"`, si dhe listat publike `rows`, `charges`, `messages`.
Tarifat dhe teksti i konfirmimit nuk u ndryshuan.

Skedarët `PricingInterface.java` dhe `SMSNotfier.java` ishin mbetje që nuk kompajloheshin
(klasa `Pricing` e dyfishtë, mungonin import-et). Ato u zbrazën dhe u zëvendësuan nga
`Pricing.java` dhe `ConfirmationNotifier.java`.

## 4. Testet
Testi fillestar u ruajt. U shtuan dy teste:
- **Kurs pa vende që në fillim:** rezultati `FULL`, asnjë pagesë, rezervim apo njoftim.
- **Student STANDARD rezervon i pari:** `CONFIRMED`, pagesa `[10000]` centë, mesazhi `... 100,00 €`.

## 5. Vendimi
**Cili komponent e përcakton rendin e veprimeve?** `ReservationService`. Ai është koordinatori:
kontrollon vendin → llogarit çmimin → paguan → zë vendin → ruan → njofton.
Komponentët e tjerë nuk dinë për njëri-tjetrin.

**Çfarë ndodh nëse njoftimi dështon pas ruajtjes?** Pagesa është regjistruar, vendi është zënë dhe
rezervimi është ruajtur, por studenti nuk merr mesazh. Përjashtimi del jashtë `reserve`, kështu që
thirrësi nuk merr `"CONFIRMED"` edhe pse rezervimi ekziston. Pra gjendja mbetet e paqëndrueshme.
Meqë njoftimi është hapi i fundit dhe nuk ndryshon të dhëna, zgjidhja e arsyeshme është që
rezervimi të mbetet i vlefshëm. Dështimi i njoftimit duhet trajtuar veçmas (p.sh. kapet dhe
regjistrohet për ta ridërguar më vonë), pa e anuluar pagesën. Ky vendim i përket vetëm
`ReservationService`, sepse ai e zotëron rendin e hapave.

## Ekzekutimi
```bash
cd Week-02/01-SRP/Java
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
java -cp out ReservationTest
```
Skedarët e kompajluar (`out/`) nuk përfshihen në commit.
