# Prova pràctica d'entrenament
## Llegeix amb atenció:

A l'arxiu [1a_part.kt](./1a_part.kt) hi ha el resultat (incorrecte en alguns punts) d'un prompt en què hem demanat una app per consultar el catàleg d'una biblioteca.
L'app carrega en un RecyclerView una llista de llibres i mostra per a cadascun el títol, l'autor, el gènere, l'any, la valoració i la disponibilitat.

També incorpora una cerca per títol o autor, un interruptor per mostrar només els llibres disponibles, i un botó flotant que s'encongeix en fer scroll.

A l'arxiu [2a_part.kt](./2a_part.kt) hi ha el resultat que ens ha donat la IA per afegir una pantalla amb el detall del llibre.

Aspecte esperat:
 ![resultat final](./screenshot.png)

## Tasques:

- Crea un projecte nou i fes el primer commit.

- Realitza els passos que veuràs a continuació.

- Has d'anar fent commits cada vegada que assoleixis alguna fita (segons el teu criteri), amb una descripció molt breu. Pots fer referència als punts de l'examen.


Cal que facis funcionar l'app, amb un resultat semblant a l'indicat.

# Passos

## 0. Desactivar l'assistent d'IA a Settings

Grava la pantalla i mostra com es desactiva la IA per a aquest projecte
(cal anar al botó de l'esquerra del Build).



## 1. Primera part-OK

Crea un projecte nou de tipus Empty Views Activity a Android Studio.

Arxiu: 1a_part.kt


### 1.1 Creació dels arxius necessaris i correcció de les primeres fallades evidents (1 punt)-OK

Separa el codi en arxius, un per a cada classe. Soluciona els primers errors (fins al punt següent).

A l'adapter hi falta una funció obligatòria: implementa-la.- PENDIENTE: RENDERITZAT Y TODO ONCREATEVIEWHOLDER

### 1.2 Layouts fragment_llibres.xml i item_llibre.xml (2 punts)-OK
Arregla el layout del fragment_llibres. Hi falten alguns components i atributs.
El botó flotant ha de quedar a la part inferior dreta, per sobre de la llista.

Revisa també l'item_llibre: al LinearLayout que conté el gènere i la valoració li falten atributs, i hi ha un error de dimensionat a la fila.
El gènere i l'any han de quedar a l'esquerra i les estrelles a la dreta, alineats verticalment.

En aquest punt, la teva aplicació ja hauria de compilar.

### 1.3 Afegir a la MainActivity una toolbar amb menú d'opcions (1 punt)-ok
La toolbar ha de mostrar el títol "Biblioteca" i un menú amb dues opcions:
- "Ordenar", amb icona, visible a la toolbar. No cal que faci res.
- "Quant a", dins del menú desplegable. En prémer-la, ha de mostrar un Toast amb el text "Biblioteca v1.0".

### 1.4 Iniciar el LlibresFragment (1 punt)-ok

La MainActivity ha de carregar (per codi) el LlibresFragment a l'inici.

Si l'app es tanca en obrir-se o la llista no es mostra, revisa el **Logcat** i l'ordre en què s'inicialitzen les coses al fragment.

### 1.5 Finalitza la programació del holder (2 punts)-ok
Acaba les variables necessàries i la funció de renderitzar que falta al holder.

- El text de la vista tvGenereAny ha de tenir el format: `Novel·la · 1962`
- El RatingBar ha de mostrar la valoració del llibre.
- Posa de color diferent el text de la disponibilitat (vista tvDisponibilitat) en funció de si el llibre està:
  - Disponible: #4CAF50
  - Prestat: #F44336
  - Reservat: #FF9800
- Si el llibre està prestat, la targeta s'ha de veure semitransparent (alpha 0.5). Comprova que, en fer scroll, els altres llibres no es queden semitransparents.


### 1.6 Adequació del codi i dels layouts (1 punt)-OK

(S'avaluarà la solució en general.)

- L'aplicació funciona com s'espera: la cerca ha de trobar llibres per títol o per autor, sense distingir majúscules de minúscules.
- Utilitza preferiblement la sintaxi pròpia de Kotlin.
- Utilitza el layout més adient en cada cas.
- Els layouts han d'estar correctament dimensionats. Fes atenció a si falten marges, si els elements se surten del seu parent, etc.
- Utilitza recursos en lloc de valors escrits directament al codi o als layouts: textos a `strings.xml` i colors a `colors.xml` (també els de l'apartat 1.5).
- Té en compte l'accessibilitat: descripcions (`contentDescription`) als elements gràfics que ho necessitin, contrast suficient entre text i fons, i mides de text i d'àrees tàctils adequades.

## 2. Segona part

Afegeix el codi que veuràs a l'arxiu 2a_part.kt.

Fes que, en fer clic en un llibre del RecyclerView, es carregui el fragment amb el detall del llibre (no cal modificar les dades del repositori en reservar).

En aquesta prova, el clic s'ha de gestionar amb la interfície `OnLlibreClickListener` que trobaràs a l'arxiu, no amb una lambda.

### 2.1 Modificació del LlibresAdapter (1 punt)
Hauràs de modificar la classe adapter en els llocs necessaris perquè rebi un `OnLlibreClickListener` i el cridi en fer clic en un ítem.

### 2.2 Modificació del LlibresFragment (1 punt)
Hauràs de fer que el fragment implementi la interfície i navegui al detall amb `DetallLlibreFragment.newInstance()`.
Tant el botó "Tornar" com el botó enrere del sistema han de tornar a la llista.

## Part 2 instruccions
Gestió dels clics a la llista- Interface Llibre On Click Listener.kt

El LlibresAdapter ha de rebre un OnLlibreClickListener pel constructor
i cridar-lo quan es faci clic en un ítem.

El LlibresFragment ha d'implementar la interfície OnLlibreClickListener.
Quan es faci clic en un llibre, ha de mostrar el detall:

val fragment = DetallLlibreFragment.newInstance(llibre.id)

i carregar-lo al contenidor de la MainActivity, de manera que en prémer
el botó "Tornar" o el botó enrere del sistema es torni a la llista.
