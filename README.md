# I AM IN DANGER
Ispirazione presa da [unethicalhackingclub](https://www.instagram.com/unethicalhackingclub/).

## Come é stato scritto?
Per ora ci sono 4 componenti (penso servano solo questi):

### ScaryImage
Il *JWindow* principale, preferito ad un classico *JFrame* perche non ha titolo e opzioni di chiusura/resize.

### IM IN DANGER
La scritta il rosso che dovrei centrare ma non avevo sbatti di capire come si facesse.

### Flash Panel
Penso il componente piu difficile, nel costuttore parte un `Timer` che scattaa ogni 5 millisecondi, questo cambia la variabile `alpha` tra 0.0 (trasparente) e 1.0 (opaco). Ogni volta
viene chiamato il metodo `.repaint()` per ridisegnare tutto il componente.
Il metodo `paintComponent` sfrutta `Graphics2D` e `AlphaComposite` per creare un effetto di dissolvenza ciclica (lampeggiamento bianco) sopra l'immagine di sfondo.

### Audio
Penso sia stata la cosa piu semplice ma ho praticamente copiato da [lui](https://www.codespeedy.com/how-to-add-audio-on-jswing-in-java/).
## Cose che devo fare
- [x] non studiare roba nuova
- [ ] loppare meglio urli
- [ ] rendere eseguibile e metterlo su chiavetta
- [ ] far muovere random cursore + premere tasti a caso




