package zf1;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import wq4.gc;

/* loaded from: classes7.dex */
public abstract class k {
    public static String a(String str) throws Throwable {
        dg1.g gVar;
        if (dg1.h.f211115c == null) {
            dg1.h.f211115c = new dg1.h();
        }
        dg1.h hVar = dg1.h.f211115c;
        if (hVar.f211116b == null) {
            hVar.d();
        }
        Iterator it = ((HashMap) hVar.f211116b).values().iterator();
        while (true) {
            if (!it.hasNext()) {
                gVar = null;
                break;
            }
            gVar = (dg1.g) it.next();
            String str2 = gVar.f211112b;
            if (str2 != null && str2.equals(str)) {
                break;
            }
        }
        if (gVar == null) {
            return null;
        }
        return gVar.f211111a;
    }

    public static String b(i8 i8Var, String str, String str2, gc gcVar) throws Throwable {
        ig1.d dVarE = ig1.f.f().e();
        if (dVarE.f269902o == 0) {
            throw new nt0.c();
        }
        EmojiInfo emojiInfoX1 = dVarE.f269893f.X1(i8Var.I0());
        if (emojiInfoX1 == null) {
            return null;
        }
        dg1.g gVarC = dg1.h.c(emojiInfoX1.getMd5());
        if (gVarC == null) {
            gVarC = new dg1.g(emojiInfoX1.getMd5(), emojiInfoX1.getMd5(), emojiInfoX1.getMd5(), emojiInfoX1.getMd5());
        }
        StringWriter stringWriter = new StringWriter();
        try {
            XmlSerializer xmlSerializerNewSerializer = XmlPullParserFactory.newInstance().newSerializer();
            xmlSerializerNewSerializer.setOutput(stringWriter);
            xmlSerializerNewSerializer.startDocument(rv.f32703b, Boolean.TRUE);
            xmlSerializerNewSerializer.startTag(null, "msg");
            xmlSerializerNewSerializer.startTag(null, "emoji");
            xmlSerializerNewSerializer.attribute(null, "fromusername", str);
            xmlSerializerNewSerializer.attribute(null, "tousername", str2);
            xmlSerializerNewSerializer.attribute(null, "type", emojiInfoX1.field_type + "");
            String str3 = emojiInfoX1.field_svrid;
            if (str3 == null) {
                str3 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "idbuffer", str3);
            xmlSerializerNewSerializer.attribute(null, "md5", gVarC.f211112b);
            xmlSerializerNewSerializer.attribute(null, "len", "1024");
            xmlSerializerNewSerializer.attribute(null, "androidmd5", gVarC.f211111a);
            xmlSerializerNewSerializer.attribute(null, "androidlen", "1024");
            xmlSerializerNewSerializer.attribute(null, "productid", emojiInfoX1.field_groupId);
            String str4 = emojiInfoX1.field_cdnUrl;
            if (str4 == null) {
                str4 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "cdnurl", str4);
            String str5 = emojiInfoX1.field_designerID;
            if (str5 == null) {
                str5 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "designerid", str5);
            String str6 = emojiInfoX1.field_thumbUrl;
            if (str6 == null) {
                str6 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "thumburl", str6);
            String str7 = emojiInfoX1.field_encrypturl;
            if (str7 == null) {
                str7 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "encrypturl", str7);
            String str8 = emojiInfoX1.field_aeskey;
            if (str8 == null) {
                str8 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "aeskey", str8);
            String str9 = emojiInfoX1.field_externUrl;
            if (str9 == null) {
                str9 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "externurl", str9);
            String str10 = emojiInfoX1.field_externMd5;
            if (str10 == null) {
                str10 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "externmd5", str10);
            xmlSerializerNewSerializer.attribute(null, "width", String.valueOf(emojiInfoX1.field_width));
            xmlSerializerNewSerializer.attribute(null, "height", String.valueOf(emojiInfoX1.field_height));
            String str11 = emojiInfoX1.field_tpurl;
            if (str11 == null) {
                str11 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "tpurl", str11);
            String str12 = emojiInfoX1.field_tpauthkey;
            if (str12 == null) {
                str12 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "tpauthkey", str12);
            String str13 = emojiInfoX1.field_attachedText;
            if (str13 == null) {
                str13 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "attachedtext", str13);
            String str14 = emojiInfoX1.field_attachTextColor;
            if (str14 == null) {
                str14 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "attachedtextcolor", str14);
            String str15 = emojiInfoX1.field_lensId;
            if (str15 == null) {
                str15 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "lensid", str15);
            String str16 = emojiInfoX1.field_activityid;
            if (str16 == null) {
                str16 = "";
            }
            xmlSerializerNewSerializer.attribute(null, "activityid", str16);
            xmlSerializerNewSerializer.endTag(null, "emoji");
            if (emojiInfoX1.k()) {
                xmlSerializerNewSerializer.startTag(null, "gameext");
                Map mapC = da.c(emojiInfoX1.j(), "gameext", null);
                String str17 = (String) mapC.get(".gameext.$type");
                if (str17 == null) {
                    str17 = "";
                }
                String str18 = (String) mapC.get(".gameext.$content");
                if (str18 == null) {
                    str18 = "";
                }
                if (!str17.equals("") && !str18.equals("")) {
                    xmlSerializerNewSerializer.attribute(null, "type", str17.concat(""));
                    xmlSerializerNewSerializer.attribute(null, "content", str18.concat(""));
                    xmlSerializerNewSerializer.endTag(null, "gameext");
                }
                stringWriter.close();
                return "";
            }
            if (i8Var.j() != null && !TextUtils.isEmpty(i8Var.j())) {
                wn4.b bVar = new wn4.b();
                try {
                    bVar.fromXml(i8Var.j());
                    if (bVar.k() != null) {
                        wn4.c.a(bVar, xmlSerializerNewSerializer);
                    }
                } catch (Throwable th6) {
                    m2.n("MicroMsg.BackupUtil.EmojiConvert", th6, "extCommonInfo.fromXml err", new Object[0]);
                }
            }
            xmlSerializerNewSerializer.endTag(null, "msg");
            xmlSerializerNewSerializer.endDocument();
            stringWriter.flush();
            stringWriter.close();
            String string = stringWriter.getBuffer().toString();
            try {
                return string.substring(string.indexOf("<msg>"), string.indexOf("</msg>") + 6);
            } catch (Exception unused) {
                return "";
            }
        } catch (IOException e16) {
            m2.n("MicroMsg.BackupUtil.EmojiConvert", e16, "", new Object[0]);
            return "";
        } catch (IllegalArgumentException e17) {
            m2.n("MicroMsg.BackupUtil.EmojiConvert", e17, "", new Object[0]);
            return "";
        } catch (IllegalStateException e18) {
            m2.n("MicroMsg.BackupUtil.EmojiConvert", e18, "", new Object[0]);
            return "";
        } catch (XmlPullParserException e19) {
            m2.n("MicroMsg.BackupUtil.EmojiConvert", e19, "", new Object[0]);
            return "";
        }
    }
}
