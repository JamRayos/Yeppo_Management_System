package yeppo.yeppo.security;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;

public class CryptoService {
    private static final int SALT_LENGTH = 16; //random dara added to a password hashing process. Prevents same passwords to have identical hashes
    private static final int HASH_LENGTH = 32; //length of the resulting hash in bytes. 32 bytes = 256 bits. Argon2 output not password length
    private static final int ITERATIONS = 3; // number of passes argon2 performs over its allocated memory
    private static final int MEMORY_KIB = 65536; //determines how much memory Argon2 uses 65536 KiB = 64 MiB
    private static final int PARALLELISM = 1; // number of parallel lanes used by argon2. affetcs how the algo performs its computation

    private final Argon2 argon2 = Argon2Factory.create(
            Argon2Factory.Argon2Types.ARGON2id, SALT_LENGTH, HASH_LENGTH
    ); //argon2 initialization
    private final SecureRandom secureRandom = new SecureRandom(); //generates unpredictable random numbers

    public String hashPassword(char[] rawPassword) {
        try {
            return argon2.hash(ITERATIONS, MEMORY_KIB, PARALLELISM, rawPassword);
        } finally {
            argon2.wipeArray(rawPassword);
        }
    } //converts user plain-text password into a secure password hash. the reason for using char is that String is immutable (cannot be directly changed after creation)

    public boolean verifyPassword(String storedHash, char[] candidatePassword){
        try{
            return argon2.verify(storedHash, candidatePassword);
        } finally {
            argon2.wipeArray(candidatePassword);
        }
    }

    public String generateSixDigitOTP() {
        int code = secureRandom.nextInt(1_000_000); //generates random integer between 0 and 1,000,000
        return String.format("%06d", code);
    }

    public String hashOTP (String rawOTP) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(rawOTP.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 unavailable", e);
        }
    }
    //messagedigest is java's class used to calculate cryptographic hash values
    public boolean verifyOTP (String storedHexHash, String candidateOTP) {
        byte[] expected = HexFormat.of().parseHex(storedHexHash);
        byte[] actual = HexFormat.of().parseHex(hashOTP(candidateOTP));
        return MessageDigest.isEqual(expected, actual);
    }
}
