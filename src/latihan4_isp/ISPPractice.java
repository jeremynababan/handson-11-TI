package latihan4_isp;

// import latihan4_isp.good.*;

import java.util.*;

public class ISPPractice {
    public static void main(String[] args) {

        printHeader("LATIHAN 4 – INTERFACE SEGREGATION PRINCIPLE (ISP)");
        printSection("PENJELASAN SINGKAT");
        System.out.println("""
                Interface Segregation Principle (ISP):
                "A client should not be forced to depend on methods it does not use."

                Studi kasus:
                Sistem pengelolaan dokumen dengan berbagai capability berbeda.
                Versi BAD: 1 interface besar memaksa semua dokumen punya semua method.
                Versi GOOD: Memecah interface sesuai capability.
                """);

        line();
        printSection("BAD PRACTICE – Melanggar ISP (Fat Interface)");

        System.out.println("> Testing PDF Document (BAD)");
        latihan4_isp.bad.Document pdf = new latihan4_isp.bad.PdfDocument("Contract.pdf");
        pdf.read();
        pdf.print();

        System.out.println("\n> Trying to edit PDF (NOT SUPPORTED)");
        try {
            pdf.edit("New content");
        } catch (UnsupportedOperationException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        System.out.println("\n> Testing Image Document (BAD)");
        latihan4_isp.bad.Document image = new latihan4_isp.bad.ImageDocument("Photo.jpg");
        image.read();

        System.out.println("\n> Trying to print Image (NOT SUPPORTED)");
        try {
            image.print();
        } catch (UnsupportedOperationException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        printSubsection("Analisis Violation");
        System.out.println("""
                Interface `Document` terlalu besar:
                - Semua dokumen dipaksa memiliki:
                    read(), edit(), print(), calculate(), resize()
                - Padahal kemampuan tiap dokumen berbeda.

                Dampak:
                - Banyak UnsupportedOperationException
                - Tidak scalable
                - Tidak fleksibel
                - Tidak type-safe
                """);

        line();
        printSection("GOOD PRACTICE – Mengikuti ISP (Capability Interfaces)");
        System.out.println("> Silakan uncomment block GOOD setelah refactoring Anda selesai.\n");


        //
        // ===================
        // UNCOMMENT AFTER REFACTORING
        // ===================
        //
        /*
        System.out.println("--- Testing PDF Document (GOOD) ---");
        PdfDocument goodPdf = new PdfDocument("Contract.pdf");
        goodPdf.read();
        goodPdf.print();

        System.out.println("\n--- Testing Word Document (GOOD) ---");
        WordDocument word = new WordDocument("Report.docx");
        word.read();
        word.edit("Updated content for the report");
        word.print();

        System.out.println("\n--- Testing Spreadsheet Document (GOOD) ---");
        SpreadsheetDocument sheet = new SpreadsheetDocument("Budget.xlsx");
        sheet.read();
        sheet.edit("A1 = 1000");
        sheet.calculate("SUM(A1:A10)");
        sheet.print();

        System.out.println("\n--- Testing Image Document (GOOD) ---");
        ImageDocument goodImage = new ImageDocument("Photo.jpg");
        goodImage.read();
        goodImage.resize(800, 600);

        printSubsection("Polymorphism dengan Interface Capabilities");

        System.out.println("> Daftar dokumen yang bisa dibaca:");
        List<Readable> readableDocs = List.of(
                new PdfDocument("Doc1.pdf"),
                new ImageDocument("Img1.jpg"),
                new WordDocument("Text.docx")
        );
        readableDocs.forEach(Readable::read);

        System.out.println("\n> Daftar dokumen yang bisa dicetak:");
        List<Printable> printableDocs = List.of(
                new PdfDocument("Doc.pdf"),
                new WordDocument("Report.docx"),
                new SpreadsheetDocument("Data.xlsx")
        );
        printableDocs.forEach(Printable::print);

        printSubsection("Analisis Benefit Refactoring");
        System.out.println(\"\"\"
                Keuntungan mengikuti ISP:
                ✓ Interface terfokus dan jelas
                ✓ Class hanya implement method yang dibutuhkan
                ✓ Menghilangkan semua UnsupportedOperationException
                ✓ Compile-time safety — Error ketahuan sebelum runtime
                ✓ Mudah menambahkan jenis dokumen baru
                \"\"\");
        */

        printEnd();
    }


    // =====================================================================
    // HELPER METHODS UTK MEMBUAT OUTPUT LEBIH RAPI DAN INTERAKTIF
    // =====================================================================

    private static void printHeader(String title) {
        System.out.println("=".repeat(70));
        System.out.println("> " + title);
        System.out.println("=".repeat(70) + "\n");
    }

    private static void printSection(String title) {
        System.out.println("\n" + title.toUpperCase());
        System.out.println("-".repeat(title.length()));
    }

    private static void printSubsection(String title) {
        System.out.println("\n> " + title);
    }

    private static void line() {
        System.out.println("\n" + "=".repeat(70) + "\n");
    }

    private static void printEnd() {
        System.out.println("\n".repeat(1));
        System.out.println("=".repeat(70));
        System.out.println("> END OF ISP PRACTICE");
        System.out.println("=".repeat(70));
    }
}
