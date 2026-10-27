# Lekce 05 – tabulka životního cyklu

| Scénář | Můj předpoklad                                            | Skutečnost z Logcatu                                    | Proč se to liší                                            |
|---|-----------------------------------------------------------|---------------------------------------------------------|------------------------------------------------------------|
| 1. Start aplikace z ikony | onCreate()->onStart()->onResume()                         | onCreate->onStart->onResume                            | uhodl jsem, neliší se                                      |
| 2. Rotace displeje | onPause()->onStop->onDestroy->onCreate->onStart->onResume | onPause->onStop->onDestroy->onCreate->onStart->onResume | uhodl jsem, neliší se                                      |
| 3. Stisk Home | onPause->onStop                                           | onPause->onStop                                         | uhodl jsem, neliší se                                      |
| 4. Návrat do aplikace | onRestart->onStart->onResume                              | onRestart->onStart->onResume                            | uhodl jsem, neliší se                                      |
| 5. Stisk Zpět na MainActivity | onPause->onStop->onDestroy                                | onPause->onStop                                         | Instance aktivity se nezničí, pouze je zastavená na pozadí |
| 6. adb shell am kill na pozadí + návrat | onDestroy->onCreate->onStart->onResume                    |                                                         |                                                            |