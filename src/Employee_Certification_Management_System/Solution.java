package Employee_Certification_Management_System;

import java.util.*;

class CertificationRecord {

    String certId;
    String employeeName;
    String certName;
    float validityYears;
    int marks;

    CertificationRecord(String certId, String employeeName,
                        String certName, float validityYears,
                        int marks) {

        this.certId = certId;
        this.employeeName = employeeName;
        this.certName = certName;
        this.validityYears = validityYears;
        this.marks = marks;
    }
}

class CertificationRepository {

    String companyName;
    HashMap<String, CertificationRecord> certMap;

    CertificationRepository(String companyName,
                            HashMap<String, CertificationRecord> certMap) {

        this.companyName = companyName;
        this.certMap = certMap;
    }

    CertificationRecord findHighestMarksCertification() {

        if (certMap.isEmpty()) {
            return null;
        }

        CertificationRecord highest = null;

        for (CertificationRecord c : certMap.values()) {

            if (highest == null || c.marks > highest.marks) {
                highest = c;
            }
        }

        return highest;
    }

    List<CertificationRecord> sortCertificationsByValidity() {

        if (certMap.isEmpty()) {
            return null;
        }

        List<CertificationRecord> list =
                new ArrayList<>(certMap.values());

        Collections.sort(list,
                (a, b) -> Float.compare(
                        a.validityYears,
                        b.validityYears
                )
        );

        return list;
    }
}

public class Solution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        HashMap<String, CertificationRecord> certMap =
                new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {

            String certId = sc.nextLine();
            String employeeName = sc.nextLine();
            String certName = sc.nextLine();

            float validityYears =
                    Float.parseFloat(sc.nextLine());

            int marks =
                    Integer.parseInt(sc.nextLine());

            CertificationRecord c =
                    new CertificationRecord(
                            certId,
                            employeeName,
                            certName,
                            validityYears,
                            marks
                    );

            certMap.put(certId, c);
        }

        CertificationRepository repo =
                new CertificationRepository("TCS", certMap);

        CertificationRecord highest =
                repo.findHighestMarksCertification();

        if (highest == null) {
            System.out.println("No Data Found.");
        } else {

            System.out.println(highest.certId);
            System.out.println(highest.employeeName);
            System.out.println(highest.certName);
            System.out.println(highest.validityYears);
            System.out.println(highest.marks);
        }

        List<CertificationRecord> sorted =
                repo.sortCertificationsByValidity();

        if (sorted == null) {
            System.out.println("No Data Found.");
        } else {

            for (CertificationRecord c : sorted) {
                System.out.println(c.validityYears);
            }
        }

        sc.close();
    }
}
