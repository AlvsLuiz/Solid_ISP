package view;

import model.Fax;
import model.Faxable;
import model.MultiFunctionalPrinter;
import model.Printable;
import model.Scanable;
import model.Scanner;
import model.StandardPrinter;
import model.Xeroxable;

public class Main {
	
	public static void main(String[] args) {
		String content = "Conteúdo para operação de I/O";
		
		Faxable deviceFax = new MultiFunctionalPrinter();
		Printable devicePrinter = new MultiFunctionalPrinter();
		Scanable deviceScan = new MultiFunctionalPrinter();
		Xeroxable deviceXerox = new MultiFunctionalPrinter();
		fax(deviceFax, content);
		print(devicePrinter, content);
		scann(deviceScan, content);
		xerox(deviceXerox, content);
		System.out.println("\n\n");
		
		
		Faxable fax = new Fax();
		fax(fax, content);
		System.out.println("\n\n");
		
		
		Printable print = new StandardPrinter();
		print(print,content);
		System.out.println("\n\n");
		
		
		Scanable scan = new Scanner();
		Xeroxable xerox = new Scanner();
		scann(scan,content);
		xerox(xerox,content);
		

		// Experimente os outros tipo de IODevice
		//device = new Fax();
		//device = new StandardPrinter();
		
		
		
		
	}

	
	private static void fax(Faxable device, String content) {
		device.faxDocument(content);
	}
	
	private static void print(Printable device, String content) {
		device.printDocument(content);
	}
	
	private static void scann(Scanable device, String content) {
		device.scanDocument(content);
	}
	
	private static void xerox(Xeroxable device, String content) {
		device.xeroxDocument(content);
	}
}
