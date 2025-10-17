package com.codegnan.oop.interfaces;
	public class VlcPlayer implements AdvanceMediaPlayer{

		@Override
		public void playVlc(String fileName) {
			System.out.println("Playing vlc file :"+fileName);
			
		}

		@Override
		public void playMp4(String file) {
			//Do nothing vlc player does not support Mp4 in this example 
			
		}

	}


	
