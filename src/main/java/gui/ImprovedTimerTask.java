package gui;

import java.util.Timer;
import java.util.TimerTask;


/**
 * Klasse, die TimerTask erweitert. Enthält eine Variable zur
 * Prüfung, ob der TimerTask aktuell läuft oder nicht.
 *
 * @author Yanik Recke
 */
public class ImprovedTimerTask extends TimerTask {
    /** Gibt an, ob der TimerTask läuft oder nicht */
    private boolean isRunning;
    /** Der Timer */
    private final Timer timer;


    /**
     * Konstruktor, der einen Timer entgegennimmt.
     *
     * @param timer - der Timer, der den eigenen TimerTask starten soll
     */
    public ImprovedTimerTask(Timer timer){
        this.timer = timer;
    }

    @Override
    public void run() {
        this.isRunning = true;
    }

    /**
     * Getter für isRunning
     *
     * @return - true, wenn der TimerTask läuft, false, wenn nicht
     */
    public boolean getIsRunning() {
        return this.isRunning;
    }


    /**
     * Beendet nicht nur den eigenen TimerTask, sondern
     * auch den Timer.
     *
     * @return - Wahrheitswert
     */
    @Override
    public boolean cancel() {
        this.isRunning = false;
        this.timer.cancel();
        this.timer.purge();
        return super.cancel();
    }
}
