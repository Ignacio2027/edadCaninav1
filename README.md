# 🐶 EdadCanina · v1

Aplicación Android (Java) que calcula la edad "humana" de un perro multiplicando su edad por 7.

Esta es la **versión 1**: funciona, pero no comprueba lo que escribe el usuario. Tu tarea es convertirla en la **versión 2** (rama `v2-validacion`), que valida la entrada y controla los errores sin que la app se cierre.

---

## Objetivos

Al terminar sabrás:

- Detectar por qué una app se cierra (`NumberFormatException`) y evitarlo con `try/catch`.
- Validar datos de entrada: campo vacío, texto no numérico y rango de valores.
- Mostrar errores al usuario con `EditText.setError()`.
- Sustituir "números mágicos" por constantes.
- Llevar los textos a `strings.xml` y usar formatos con varios parámetros.
- Trabajar en una rama de Git distinta de `main`.

---

## Paso 0 · Prepara el proyecto

1. Haz un **fork** de este repositorio (botón *Fork*) y clona tu fork:
   ```bash
   git clone https://github.com/TU_USUARIO/edadCaninav1.git
   ```
2. Ábrelo en Android Studio y ejecútalo en el emulador.

## Paso 1 · Rompe la app (a propósito)

Antes de arreglar nada, comprueba qué falla. Prueba estas entradas y anota qué pasa:

| Entrada | ¿Qué ocurre? |
|---|---|
| *(campo vacío)* | |
| `abc` | |
| `3.5` | |
| `0` | |
| `-4` | |
| `99999999999` | |
| `400000000` | |

> 💡 Cuando la app se cierre, abre el **Logcat** y busca la excepción. ¿Qué método la lanza? ¿Por qué el último caso no cierra la app pero da un resultado absurdo?

## Paso 2 · Crea la rama de trabajo

```bash
git checkout -b v2-validacion
```

Todo lo que hagas a partir de aquí irá en esta rama; `main` se queda como está.

## Paso 3 · Corrige los fallos que ya trae la v1

Antes de añadir nada nuevo, limpia lo que hay:

1. **`activity_main.xml`**: busca la etiqueta de cierre `</TextView>>` y quita el `>` que sobra.
2. **`strings.xml`**: en `tu_edad_format` hay una falta de ortografía ("fuero"). Corrígela.
3. **Texto escrito "a fuego"**: el `android:hint="Ejemplo: 6"` del `EditText` está directamente en el layout. Llévalo a `strings.xml` con el nombre `hint_edad` y úsalo con `@string/hint_edad`.
   > 💡 Android Studio marca este aviso en amarillo (*Hardcoded string*). Prueba `Alt + Enter` encima.
4. **`MainActivity.java`**: hay tres `import` que no se usan (`Insets`, `ViewCompat`, `WindowInsetsCompat`). Elimínalos (`Ctrl + Alt + O`).

## Paso 4 · Añade los mensajes de error

En `res/values/strings.xml` añade tres textos nuevos:

```xml
<string name="error_vacio">Introduce la edad de tu perro</string>
<string name="error_no_numero">Introduce un número entero válido</string>
<string name="error_rango">La edad debe estar entre %1$d y %2$d años</string>
```

> ❓ ¿Qué significan `%1$d` y `%2$d`? ¿En qué orden se rellenan?

## Paso 5 · Restringe la entrada desde el layout

En el `EditText` (`@+id/age_input`) añade:

```xml
android:inputType="number"
android:maxLength="2"
android:gravity="center"
android:importantForAutofill="no"
```

| Atributo | Para qué sirve |
|---|---|
| `inputType="number"` | Muestra el teclado numérico: sin letras, sin signo menos ni decimales. |
| `maxLength="2"` | No deja escribir más de 2 cifras. |
| `gravity="center"` | Centra el número en el campo. |
| `importantForAutofill="no"` | Evita que el sistema ofrezca autocompletar. |

> ⚠️ Esto **no sustituye** a la validación en Java: el campo puede quedarse vacío y nunca conviene fiarse solo de la interfaz. Por eso seguimos con el código.

## Paso 6 · Sustituye los números mágicos por constantes

Al principio de la clase `MainActivity` declara:

```java
private static final int FACTOR_CANINO = 7;
private static final int EDAD_MINIMA = 1;
private static final int EDAD_MAXIMA = 30; // ningún perro supera esta edad
```

y usa `FACTOR_CANINO` en lugar del `7`.

## Paso 7 · Convierte las vistas en atributos de la clase

Ahora `ageEdit` y `resultText` son variables locales de `onCreate()`. Como vas a usarlas desde otros métodos, decláralas como atributos:

```java
private EditText ageEdit;
private TextView resultText;
```

y en `onCreate()` asígnalas **sin volver a escribir el tipo**:

```java
ageEdit = findViewById(R.id.age_input);
resultText = findViewById(R.id.result_text);
```

> ❓ ¿Qué pasaría si dejaras `EditText ageEdit = findViewById(...)` dentro de `onCreate()`?

## Paso 8 · Saca la lógica del botón a un método

El `setOnClickListener` debe quedar así de corto:

```java
button1.setOnClickListener(view -> calcularEdad());
```

Toda la lógica pasa a un método nuevo: `private void calcularEdad()`.

## Paso 9 · Crea un método para mostrar errores

```java
private void mostrarError(String mensaje) {
    // 1. Mostrar el mensaje en el EditText (setError)
    // 2. Poner el foco en el EditText (requestFocus)
    // 3. Borrar el resultado anterior del TextView
}
```

## Paso 10 · Valida la entrada en `calcularEdad()`

Implementa el método siguiendo este orden. En cuanto algo falle, llama a `mostrarError(...)` y sal con `return`:

1. **Leer** el texto del `EditText` quitando espacios (`trim()`).
2. **¿Está vacío?** → `error_vacio`. Recuerda que `Integer.parseInt("")` lanza `NumberFormatException`.
3. **Convertir a `int`** dentro de un `try/catch (NumberFormatException e)` → si falla, `error_no_numero`.
4. **¿Está en rango?** Si `age < EDAD_MINIMA || age > EDAD_MAXIMA` → `error_rango`. Para rellenar `%1$d` y `%2$d`:
   ```java
   getString(R.string.error_rango, EDAD_MINIMA, EDAD_MAXIMA)
   ```
5. **Todo correcto**: quita el error del campo (`setError(null)`), calcula `age * FACTOR_CANINO` y muestra el resultado con `tu_edad_format`.

> ❓ ¿Por qué limitar la edad a 30 evita también el desbordamiento que viste en el Paso 1?

## Paso 11 · Vuelve a probar

Comprueba que **la app nunca se cierra**:

| Entrada | Resultado esperado |
|---|---|
| *(vacío)* | Error: "Introduce la edad de tu perro" |
| `0` | Error: "La edad debe estar entre 1 y 30 años" |
| `31` | Error de rango |
| `1` | "Si tu perro fuera humano tendría 7 años" |
| `30` | "Si tu perro fuera humano tendría 210 años" |

> 💡 Con el teclado numérico no puedes escribir `abc` ni `-4`. ¿Cómo comprobarías que el `try/catch` funciona? (Pista: quita `inputType` un momento.)

## Paso 12 · Guarda y sube tu trabajo

```bash
git add .
git commit -m "Validación de la entrada y control de errores aritméticos"
git push -u origin v2-validacion
```

Comprueba en GitHub que tu fork tiene ahora dos ramas: `main` y `v2-validacion`.

---


---

## EdadCaninaMVC

### Qué reto he hecho y cómo lo he resuelto

He hecho el reto **«Casos raros»**: ver qué hace la app con `05` y con `+5`.

Decidí que **los dos son válidos y valen 5**, porque significan lo mismo que `5`. Java ya los entiende, así que no hizo falta cambiar el modelo. Lo que hice fue:

- Añadir un comentario en el modelo que explica la decisión.
- Escribir 5 pruebas nuevas (`05`, `+5`, `00`, `-4` y `3,5`) para dejar la decisión por escrito.

Además, cada paso de la guía tiene su commit (`Paso N: ...`) y su etiqueta (`paso-1` a `paso-7`).

**Experimento del giro (paso 7):** antes de arreglarlo, al girar la pantalla se creaba una Activity nueva con un modelo nuevo y vacío. Así se perdía el resultado (42) y el estado del cálculo. Ahora se guarda el texto y si ya se había calculado, y al volver se calcula otra vez.

### Explícalo con tus palabras

**1. Diferencia entre `@{...}` y `@={...}`**

- `@{...}` va **en un solo sentido**: el modelo manda y la pantalla se limita a mostrar. Lo uso en el resultado.
- `@={...}` va **en los dos sentidos**: lo que escribes en el campo llega al modelo, y si el modelo cambia, se actualiza el campo. Lo uso en la edad.

**2. Qué pasa desde que pulsas Calcular hasta que sale «42»**

1. Pulso **Calcular**. El XML tiene enlazado el clic con el controlador.
2. El controlador llama a `modelo.calcular()`. No hace nada más.
3. El modelo comprueba que el texto no esté vacío, que sea un número y que esté entre 1 y 30.
4. Como `6` es correcto, calcula 6 × 7 = 42 y lo guarda.
5. Avisa de que han cambiado la edad humana y la validación.
6. La pantalla se entera sola: escribe el texto con el 42, lo hace visible y quita el error del campo.

La Activity no interviene en ningún momento.

**3. Cambiar el factor de 7 a 6**

Cambiaría `FACTOR_CANINO = 7` por `6` y **solo en `EdadCaninaModelo`**. Es el único sitio con esa regla: la vista y el controlador no saben que existe un 7, solo muestran lo que dice el modelo. Las pruebas que esperan 42 darían 36, así que habría que actualizar esos números.

### Calificación

| Criterio | Puntos | Por qué |
|---|---|---|
| 1 · DataBinding sin `findViewById` | 1,5 / 1,5 | DataBinding activado, layout con `<layout>`, `DataBindingUtil` y ningún `findViewById` |
| 2 · Modelo separado y observable | 2,5 / 2,5 | `EdadCaninaModelo` y `Validacion` sin `android.*`, `BaseObservable`, `@Bindable`, avisos solo si hay cambio, setters del resultado privados y el resultado caduca al cambiar el texto |
| 3 · Vista enlazada | 2 / 2 | `<data>` con variables e imports, `@={}` en la entrada, `@{}` en el resultado, error con `@BindingAdapter` en el paquete `vista`, y la Activity sin `setText` ni `setError` |
| 4 · Controlador y eventos | 1,5 / 1,5 | Controlador sin vistas, un método por acción, clics enlazados en el XML y Limpiar funciona |
| 5 · Estado al girar | 1 / 1 | `onSaveInstanceState` guarda lo mínimo con claves constantes y se restaura antes de enlazar |
| 6 · Pruebas, historial y documentación | 1,5 / 1,5 | 25 pruebas en verde, un commit y una etiqueta por paso, comentarios que explican el porqué y este README |
| **Total** | **10 / 10** | |

## ✅ Lista de comprobación

- [ ] La app no se cierra con ninguna entrada.
- [ ] Todos los textos están en `strings.xml` (ningún aviso *Hardcoded string*).
- [ ] No quedan números mágicos en `MainActivity`.
- [ ] `onCreate()` solo prepara la pantalla; la lógica está en `calcularEdad()`.
- [ ] El trabajo está en la rama `v2-validacion`, no en `main`.
