# Slatki kutak - aplikacija za poslastičarnicu

Desktop aplikacija (Java Swing) za vođenje poslastičarnice: ponuda kolača, torti i sladoleda,
registracija kupaca sa popustima, pravljenje narudžbina sa računom i pregled prometa.

## Kako se pokreće

1. Klonirati repozitorijum: `git clone <link-repozitorijuma>`
2. U Eclipse-u: `File > Import > General > Existing Projects into Workspace`, izabrati folder projekta.
3. Pokrenuti klasu `app.Main` (desni klik > `Run As > Java Application`).

Potrebna je Java 8 ili novija.

## Struktura (paketi)

| Paket | Klase |
|---|---|
| `model` | `Poslastica` (apstraktna), `Kolac`, `Torta`, `Sladoled`, `Kupac`, `StudentskiKupac`, `VipKupac`, `Naplativ` (interfejs), `StavkaNarudzbine`, `Narudzbina`, `Poslasticarnica`, `NedovoljnoNaStanjuException` |
| `gui` | `MainFrame`, `PonudaPanel`, `KupciPanel`, `NarudzbinaPanel`, `IstorijaPanel`, `PoslasticaDijalog`, `Tema`, `Osvezivo` (interfejs) |
| `app` | `Main` - pokretanje aplikacije i početni podaci |

## Primena OOP principa

- **Enkapsulacija:** atributi su `private`, a setteri proveravaju podatke i bacaju `IllegalArgumentException`.
- **Nasleđivanje:** `Poslastica` -> `Kolac`, `Torta`, `Sladoled`; `Kupac` -> `StudentskiKupac`, `VipKupac`.
- **Polimorfizam:** `@Override` metode `izracunajCenu()`, `getOpis()`, `getTip()`, `getProcenatPopusta()`
  pozivaju se preko promenljivih i lista roditeljskog tipa.
- **Apstrakcija:** apstraktna klasa `Poslastica` i interfejsi `Naplativ` i `Osvezivo`.
- **Kolekcije:** `ArrayList` poslastica, kupaca, narudžbina i stavki narudžbine.
