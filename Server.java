import java.math.BigInteger;
import java.util.Random;
/**
 * Created by naveed on 2/15/15.
 */
public class Server {
    public static void main(String[] args) 
    {
        Boolean debug=false;
    	if(args.length != 2) { System.out.println("Invalid arguments, exiting..."); return; }
    	
        String filename = args[0];
        String clientFilename = args[1];
	
        Inputs inputs = new Inputs(filename);

        BigInteger[] serverInputs = inputs.getInputs();

        BigInteger[] encryptedPolyCoeffs = (BigInteger[])StaticUtils.read(clientFilename);
        BigInteger publicKey = (BigInteger)StaticUtils. read("ClientPK.out");

        Paillier paillier = new Paillier();
        paillier.setPublicKey(publicKey);

        BigInteger[] encryptedPolyEval = new BigInteger[serverInputs.length];

        /* TODO: implement server-side protocol here.
         * For each sj in serverInputs:
			- Pick a random rj
			- Homomorphically evaluate P(sj)
			- Compute E_K(rj P(sj) + sj)
			- Set encryptedPolyEval[j] = E_K(rj P(sj) + sj)
        */
 	    // ------ Your code goes here. --------
        
        // For each server input sj
        for(int j = 0; j < serverInputs.length; j++) {
            BigInteger sj = serverInputs[j];
            
            // 1. Pick a random rj
            BigInteger rj = randomBigInt(paillier.getPublicKey());
            
            // 2. Homomorphically evaluate P(sj)
            // P(sj) = c0 + c1*sj + c2*sj^2 + ... + cn*sj^n
            BigInteger encryptedPolyEvalAtSj = paillier.Encryption(BigInteger.ZERO);
            
            for(int k = 0; k < encryptedPolyCoeffs.length; k++) {
                BigInteger encryptedCoeff = encryptedPolyCoeffs[k];
                BigInteger sjPower = sj.modPow(BigInteger.valueOf(k), paillier.getPublicKey());
                BigInteger term = paillier.const_mul(encryptedCoeff, sjPower);
                encryptedPolyEvalAtSj = paillier.add(encryptedPolyEvalAtSj, term);
            }
            
            // 3. Compute E_K(rj P(sj) + sj)
            // E_K(rj P(sj)) = rj * E_K(P(sj)) = const_mul(E_K(P(sj)), rj)
            BigInteger rjTimesPolyEval = paillier.const_mul(encryptedPolyEvalAtSj, rj);
            
            // E_K(sj)
            BigInteger sjEncrypted = paillier.Encryption(sj);
            
            // E_K(rj P(sj) + sj) = E_K(rj P(sj)) + E_K(sj)
            encryptedPolyEval[j] = paillier.add(rjTimesPolyEval, sjEncrypted);
        }
        
        StaticUtils.write(encryptedPolyEval, clientFilename+".out");
    }

    //This is not cryptographically secure random number.
    public static BigInteger randomBigInt(BigInteger n) 
    {
        Random rand = new Random();
        BigInteger result = new BigInteger(n.bitLength(), rand);
        while( result.compareTo(n) >= 0 ) {
            result = new BigInteger(n.bitLength(), rand);
        }
        return result;
    }
}
