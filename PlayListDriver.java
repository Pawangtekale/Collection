package Collection;

public class PlayListDriver {

	public static void main(String[] args) {
		
		PlayList p1 = new PlayList();
		
		p1.addSong("Jeev Bhulala ", "Sonu Nigam, Shreya", "Guru Thakur", "Lai Bhari");
		
		p1.addSong("Malhar wari ", "Ajay-Atul", "Ajay-Atul", "Agga bai arrecha");
		
		p1.addSong("Piyu Bole ", "Shreya Ghoshal", "Swanand Kirkire", "Parineeta");

		p1.addSong("Luka Chuppi ", "A.R. Rahman", "Prasoon Josh", "Rang De Basanti");
		
		p1.addSong("Aankhein Khuli ", "Udit Narayan", "Anand Bakshi", "Mohabbatein");
		
		p1.addSong("Barso Re ", "Shreya Ghoshal", " Gulzar", "Guru");
		
		p1.addSong("Zoobi Doobi ", "Sonu Nigam", "Swanand Kirkire", "3 Idiots");
		
		System.out.println(p1);
		
		p1.playNext();
		
		//p1.shufflePlaylist();
		//System.out.println(p1);
	}

}