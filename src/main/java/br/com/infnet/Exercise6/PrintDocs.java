package br.com.infnet.Exercise6;

public class PrintDocs {
    public static void main(String[] args) {
        Document pdf = new PdfDocument();
        Document html = new HtmlDocument();
        Document pdf2 = new PdfDocument();

        pdf.print();
        html.print();
        pdf2.print();
    }
}

