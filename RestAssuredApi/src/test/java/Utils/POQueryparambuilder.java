package Utils;

import java.util.HashMap;
import java.util.Map;

public class POQueryparambuilder {

    public static Map<String, Object> buildPOParams(
            int subId,
            int coId,
            String doctype,
            int singleSup,
            int supplierID,
            String callFrom,
            int leadDays,
            int isPunchout,
            String supplierAmtXml,
            int ctrctItem,
            long categoryID,
            String clientDateTime,
            String overseasMethod) {

        Map<String, Object> params = new HashMap<>();

        params.put("sub_id", subId);
        params.put("co_id", coId);
        params.put("doctype", doctype);
        params.put("singleSup", singleSup);
        params.put("supplierID", supplierID);
        params.put("callFrom", callFrom);
        params.put("leadDays", leadDays);
        params.put("isPunchout", isPunchout);
        params.put("SupplierAmtXml", supplierAmtXml);
        params.put("CtrctItem", ctrctItem);
        params.put("categoryID", categoryID);
        params.put("clientDateTime", clientDateTime);
        params.put("overseasFrtDutyCalcMethod", overseasMethod);

        return params;
    }
}
