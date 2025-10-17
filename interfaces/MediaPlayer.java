package com.codegnan.oop.interfaces;

public interface MediaPlayer {
	//method to play any audio file(by type and by filename)
	//this is the common interface that clients will use
	void play(String audioType,String fileName);

}
