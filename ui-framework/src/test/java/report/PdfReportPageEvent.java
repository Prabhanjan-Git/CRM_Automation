package report;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

public class PdfReportPageEvent
        extends PdfPageEventHelper {

    private static final Font FOOTER_FONT =
            new Font(
                    Font.FontFamily.HELVETICA,
                    8,
                    Font.NORMAL,
                    new BaseColor(
                            105,
                            110,
                            118));

    @Override
    public void onEndPage(
            PdfWriter writer,
            Document document) {

        Rectangle pageSize =
                document.getPageSize();

        String footerText =
                "CRM Test Automation"
                        + " | Confidential"
                        + " | Page "
                        + writer.getPageNumber();

        ColumnText.showTextAligned(
                writer.getDirectContent(),
                Element.ALIGN_CENTER,
                new Phrase(
                        footerText,
                        FOOTER_FONT),
                (pageSize.getLeft()
                        + pageSize.getRight())
                        / 2,
                pageSize.getBottom() + 14,
                0);
    }
}
