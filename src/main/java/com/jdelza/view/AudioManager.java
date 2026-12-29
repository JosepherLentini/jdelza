package com.jdelza.view;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import static javax.sound.sampled.Clip.LOOP_CONTINUOUSLY;

/**
 * This class handles the game’s sound effects
 */
public class AudioManager {

    private static AudioManager instance;

    private Clip soundTrackClip;

    /**
     * This method returns an instance of the class
     * @return AudioManager instance
     */
    public static AudioManager getInstance() {
        if (instance == null)
            instance = new AudioManager();
        return instance;
    }

    private AudioManager(){

        try {
            this.soundTrackClip = AudioSystem.getClip();

        }catch (LineUnavailableException e){
            e.printStackTrace();
        }
    }

    /**
     * This method takes the path of a sound as input and plays it back
     * @param filename sound path
     */
    public void play(String filename) {

        try {
            InputStream in = new BufferedInputStream(new FileInputStream(filename));
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        } catch (FileNotFoundException e1) {
            e1.printStackTrace();
        } catch (IOException e1) {
            e1.printStackTrace();
        } catch (UnsupportedAudioFileException e1) {
            e1.printStackTrace();
        } catch (LineUnavailableException e1) {
            e1.printStackTrace();
        }
    }


    public void playSoundtrack(String filename) {

        try {
            InputStream in = new BufferedInputStream(new FileInputStream(filename));
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(in);

            soundTrackClip.open(audioIn);
            soundTrackClip.start();
            soundTrackClip.loop(LOOP_CONTINUOUSLY);

        } catch (FileNotFoundException e1) {
            e1.printStackTrace();
        } catch (IOException e1) {
            e1.printStackTrace();
        } catch (UnsupportedAudioFileException e1) {
            e1.printStackTrace();
        } catch (LineUnavailableException e1) {
            e1.printStackTrace();
        }
    }


    public Clip getSoundTrackClip(){return this.soundTrackClip;}
}
