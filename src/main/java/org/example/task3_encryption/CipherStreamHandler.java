package org.example.task3_encryption;

import java.io.*;

public class CipherStreamHandler {

    // Приватний внутрішній клас для Шифрування
    private static class EncryptingOutputStream extends FilterOutputStream {
        private final int key;

        public EncryptingOutputStream(OutputStream out, int key) {
            super(out);
            this.key = key;
        }

        // Перехоплюємо метод запису одного байта і шифруємо його
        @Override
        public void write(int b) throws IOException {
            int encryptedByte = b + key;
            super.write(encryptedByte);
        }
    }

    // Приватний внутрішній клас для Дешифрування
    private static class DecryptingInputStream extends FilterInputStream {
        private final int key;

        public DecryptingInputStream(InputStream in, int key) {
            super(in);
            this.key = key;
        }

        // Перехоплюємо метод читання одного байта і дешифруємо його
        @Override
        public int read() throws IOException {
            int b = super.read();
            if (b == -1) {
                return -1;
            }
            int decryptedByte = b - key;
            return decryptedByte;
        }
    }

    public void createTestInput(String filename, String content) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(content);
        }
    }

    public void encryptFile(String inputPath, String outputPath, int key) throws IOException {
        // Читаємо вхідний файл (текст)
        try (FileInputStream fis = new FileInputStream(inputPath);
             // Записуємо у вихідний файл, обгорнутий шифрувальником
             EncryptingOutputStream eos = new EncryptingOutputStream(new FileOutputStream(outputPath), key)) {

            byte[] buffer = new byte[1024];
            int bytesRead;

            // Читаємо байти з fis і записуємо їх через eos,
            // де кожен байт буде шифруватися
            while ((bytesRead = fis.read(buffer)) != -1) {
                for (int i = 0; i < bytesRead; i++) {
                    // Передаємо байти по одному, щоб спрацював write(int b)
                    // нашого потоку-декоратора
                    eos.write(buffer[i]);
                }
            }
        }
    }

    public void decryptFile(String inputPath, String outputPath, int key) throws IOException {
        // Читаємо зашифрований файл, обгорнутий дешифрувальником
        try (DecryptingInputStream dis = new DecryptingInputStream(new FileInputStream(inputPath), key);
             // Записуємо у вихідний файл (відновлений текст)
             FileOutputStream fos = new FileOutputStream(outputPath)) {

            int byteRead;

            // Читаємо по одному байту через dis,
            // де кожен байт буде дешифруватися
            while ((byteRead = dis.read()) != -1) {
                fos.write(byteRead);
            }
        }
    }
}