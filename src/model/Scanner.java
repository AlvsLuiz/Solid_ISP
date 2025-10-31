package model;

public class Scanner implements Scanable, Xeroxable {
	@Override
	public void scanDocument(String content) {
		System.out.println("SR: scaneando documento: \n" + content);
	}
	
	@Override
	public void xeroxDocument(String content) {
		System.out.println("SR: printando documento: \n" + content);
	}
}
