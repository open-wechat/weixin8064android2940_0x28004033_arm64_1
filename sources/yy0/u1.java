package yy0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes11.dex */
public abstract class u1 {
    public static int a(Context context, String str) throws PackageManager.NameNotFoundException {
        Context contextCreatePackageContext;
        int iNextToken;
        XmlResourceParser xmlResourceParserB = null;
        try {
            contextCreatePackageContext = context.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e16) {
            m2.n("MicroMsg.YYBMarketVerify", e16, "", new Object[0]);
            contextCreatePackageContext = null;
        }
        if (contextCreatePackageContext == null) {
            return 0;
        }
        AssetManager assets = contextCreatePackageContext.getAssets();
        Resources resources = new Resources(assets, context.getResources().getDisplayMetrics(), null);
        try {
            try {
                xmlResourceParserB = b(contextCreatePackageContext, assets);
            } catch (Throwable th6) {
                if (0 != 0) {
                    xmlResourceParserB.close();
                }
                throw th6;
            }
        } catch (IOException e17) {
            m2.n("MicroMsg.YYBMarketVerify", e17, "", new Object[0]);
            if (0 != 0) {
            }
        }
        if (xmlResourceParserB == null) {
            if (xmlResourceParserB != null) {
                xmlResourceParserB.close();
            }
            return 0;
        }
        try {
            iNextToken = xmlResourceParserB.getEventType();
        } catch (XmlPullParserException e18) {
            m2.n("MicroMsg.YYBMarketVerify", e18, "", new Object[0]);
            iNextToken = 0;
        }
        while (iNextToken != 1) {
            if (iNextToken == 2) {
                String name = xmlResourceParserB.getName();
                if (!TextUtils.isEmpty(name) && name.equals("manifest")) {
                    String attributeValue = xmlResourceParserB.getAttributeValue("http://schemas.android.com/apk/res/android", AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE);
                    if (attributeValue != null && attributeValue.startsWith("@")) {
                        try {
                            attributeValue = resources.getString(Integer.parseInt(attributeValue.substring(1)));
                        } catch (Resources.NotFoundException | NumberFormatException unused) {
                        }
                    }
                    if (TextUtils.isEmpty(attributeValue)) {
                        xmlResourceParserB.close();
                        return 0;
                    }
                    int iO = x8.O(attributeValue, 0);
                    xmlResourceParserB.close();
                    return iO;
                }
            }
            try {
                iNextToken = xmlResourceParserB.nextToken();
            } catch (IOException e19) {
                m2.n("MicroMsg.YYBMarketVerify", e19, "", new Object[0]);
            } catch (XmlPullParserException e26) {
                m2.n("MicroMsg.YYBMarketVerify", e26, "", new Object[0]);
            }
        }
        xmlResourceParserB.close();
        return 0;
    }

    public static XmlResourceParser b(Context context, AssetManager assetManager) throws NoSuchMethodException, SecurityException {
        try {
            String str = (String) Context.class.getMethod("getPackageResourcePath", new Class[0]).invoke(context, new Object[0]);
            Method method = AssetManager.class.getMethod("getCookieName", Integer.TYPE);
            if (str == null && context.getPackageName().equals(Platform.ANDROID)) {
                str = "/system/framework/framework-res.apk";
            }
            for (int i16 = 1; i16 < 20; i16++) {
                if (str != null && str.equals(method.invoke(assetManager, Integer.valueOf(i16)))) {
                    return assetManager.openXmlResourceParser(i16, ShareConstants.RES_MANIFEST);
                }
            }
        } catch (Exception unused) {
        }
        return assetManager.openXmlResourceParser(ShareConstants.RES_MANIFEST);
    }
}
