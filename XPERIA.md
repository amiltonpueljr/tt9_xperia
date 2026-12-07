# TT9 — edição Xperia

Fork do [TT9](https://github.com/sspanak/tt9) com o layout do teclado de 12 teclas da Xperia.

## O que muda em relação ao TT9

- **Layout Xperia** no modo Numpad:
  ```
  [ . ][ 1 ][ 2 ][ 3 ][ ? ]
  [T9 ][ 4 ][ 5 ][ 6 ][ ! ]
  [ ⇧ ][ 7 ][ 8 ][ 9 ][ ⌫ ]
  [123][ ☺ ][ espaço ][ ⚙ ][ ↵ ]
  ```
  - **T9/abc**: alterna entre predição e multi-toque.
  - **123/abc**: alterna entre números e texto; segurar troca o idioma.
  - O layout Numpad é o padrão em qualquer aparelho com tela de toque.
- **Tema "Xperia (escuro)"** (padrão), com as cores do tema escuro do teclado Xperia.
- **Só português (BR) e inglês**, com os dicionários dentro do APK. Português é o idioma padrão.
- **Compatibilidade com qualquer caixa de texto**: "Permitir texto provisório" vem desligado e as
  letras do multi-toque aparecem na barra do teclado. Assim apertar 6 três vezes escreve "o" mesmo
  em apps que não aceitam texto provisório.

## Compilar

Com Java 17+ e o Android SDK instalados:

```bash
./gradlew assembleFullDebug
```

O APK sai em `app/build/outputs/apk/full/debug/`.
