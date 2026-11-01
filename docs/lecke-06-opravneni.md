| Stav | Co uživatel udělal | Co aplikace zobrazí |
|---|---|---|
| NEZNAMY | ještě nic | tlačítko "Zjistit moji polohu" |
| ODMITNUTO | jednou Don't allow | vysvětlení + "Rozumím, pokračovat" |
| ODMITNUTO_NATRVALO | dvakrát Don't allow | text „Bez přístupu k poloze funguje vše ostatní…“ + tlačítko "Otevřít nastavení aplikace" |
| UDELENO | While using the app / Only this time, nebo povolení v Nastavení | souřadnice, nebo hlášku o nedostupnosti |

Proč COARSE a ne FINE: přesná poloha dává podle dokumentace odhad obvykle
do 50 m, přibližná odhad v řádu 3 km². Aplikace potřebuje určit MĚSTO,
na což 3 km² stačí. Žádost o přesnou polohu by zvýšila podíl zamítnutí
a při kontrole na Google Play by ji bylo nutné zdůvodňovat.