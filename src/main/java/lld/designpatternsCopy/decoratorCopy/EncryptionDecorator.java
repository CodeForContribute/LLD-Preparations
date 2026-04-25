package lld.designpatternsCopy.decoratorCopy;

import java.util.Base64;

// Adds encryption BEFORE writing, decryption AFTER reading
public class EncryptionDecorator extends DataSourceDecorator {

    public EncryptionDecorator(DataSource wrapped) {
        super(wrapped);
    }

    @Override
    public void writeData(String data) {
        String encryptedData = Base64.getEncoder().encodeToString(data.getBytes());
        System.out.println("  [ENCRYPT] " + data + " -> " + encryptedData);
        super.writeData(encryptedData);
    }

    @Override
    public String readData() {
        String encrypted = super.readData();
        String decrypted = new String(Base64.getDecoder().decode(encrypted));
        System.out.println("  [DECRYPT] " + encrypted + " -> " + decrypted);
        return decrypted;
    }
}
