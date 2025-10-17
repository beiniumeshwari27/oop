package com.codegnan.oop.interfaces;

public class AudioPlayer implements MediaPlayer {
	private MediaAdapter mediaAdapter;

	@Override
	public void play(String audioType, String fileName) {
		if(audioType.equalsIgnoreCase("mp3")) {
			System.out.println("Playing MP3 file:"+fileName);
		}else {
			if(audioType.equalsIgnoreCase("Vlc")||audioType.equalsIgnoreCase("MP4")) {
			mediaAdapter=new MediaAdapter(audioType);
			mediaAdapter.play(audioType,fileName);
		}else{
			System.out.println("Invalid Media:"+audioType+"Format not support");
			
		}
	
	}
	}
}
	


