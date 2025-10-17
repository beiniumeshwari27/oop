package com.codegnan.oop.interfaces;
	public class Mp4Player implements AdvanceMediaPlayer{

		@Override
		public void playVlc(String fileName) {
			//do nothing vlc player does not support mp4 format
			
		}

		@Override
		public void playMp4(String file) {
			System.out.println("Playing Mp4 : "+file);
		}

	}


