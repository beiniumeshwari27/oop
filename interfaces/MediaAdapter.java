package com.codegnan.oop.interfaces;
	public class MediaAdapter implements MediaPlayer{
	private AdvanceMediaPlayer advancedmediaplayer;
	public MediaAdapter(String audioType) {
		if(audioType.equalsIgnoreCase("vlc")) {
			advancedmediaplayer=new VlcPlayer();
		}else {
			if(audioType.equalsIgnoreCase("mp4")) {
				advancedmediaplayer=new Mp4Player();
			}
		}
	}
	@Override
	public void play(String audioType, String fileName) {
		if(audioType.equalsIgnoreCase("vlc")) {
			advancedmediaplayer.playVlc(fileName);
		}else {
			if(audioType.equalsIgnoreCase("mp4")) {
				advancedmediaplayer.playMp4(fileName);
			}
		}
		
	}
	}

	