package mg.itu.p4239.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Map;

/**
 * Service : transforme n'importe quel texte (ici le mot de passe du patient)
 * en image QR code, renvoyee sous forme de data URI utilisable dans une balise img.
 */
public final class QrCodeService {

    private QrCodeService() {
    }

    public static String dataUri(String contenu, int taille) throws WriterException {
        Map<EncodeHintType, Object> hints = Map.of(
                EncodeHintType.CHARACTER_SET, "UTF-8",
                EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M,
                EncodeHintType.MARGIN, 1);

        BitMatrix matrice = new QRCodeWriter()
                .encode(contenu, BarcodeFormat.QR_CODE, taille, taille, hints);

        BufferedImage image = new BufferedImage(matrice.getWidth(), matrice.getHeight(),
                BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < matrice.getWidth(); x++) {
            for (int y = 0; y < matrice.getHeight(); y++) {
                image.setRGB(x, y, matrice.get(x, y) ? 0x000000 : 0xFFFFFF);
            }
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            ImageIO.write(image, "png", out);
        } catch (IOException e) {
            throw new IllegalStateException("Impossible de produire le PNG du QR code", e);
        }

        return "data:image/png;base64," + Base64.getEncoder().encodeToString(out.toByteArray());
    }
}
