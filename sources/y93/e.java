package y93;

import android.content.ContentValues;
import com.tencent.mm.plugin.music.cache.ipc.IPCAudioParamResponse;
import com.tencent.mm.plugin.music.model.cache.ipc.n;
import com.tencent.mm.plugin.music.model.cache.ipc.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import da3.o2;
import iv0.v;

/* loaded from: classes9.dex */
public abstract class e {
    public static String a() {
        if (d()) {
            ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
            String strB = n.b();
            if (!x8.K0(strB)) {
                return strB;
            }
        }
        m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
        return vj0.b.D();
    }

    public static ba3.a b(String str) {
        if (!d()) {
            m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
            return new ba3.a();
        }
        ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
        ia3.a aVarX0 = o2.da().x0(o.a(str));
        ba3.a aVar = new ba3.a();
        if (aVarX0 != null) {
            aVar.f13907d = aVarX0.field_wifiDownloadedLength;
            aVar.f13909f = aVarX0.field_songWifiFileLength;
            aVar.f13908e = aVarX0.field_wifiEndFlag;
            aVar.f13904a = aVarX0.field_downloadedLength;
            aVar.f13905b = aVarX0.field_songFileLength;
            aVar.f13906c = aVarX0.field_endFlag;
            aVar.f13910g = aVarX0.field_mimetype;
        }
        return aVar;
    }

    public static v c(String str) {
        if (!d()) {
            m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
            return null;
        }
        ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
        IPCAudioParamResponse iPCAudioParamResponseE = n.e(str);
        if (iPCAudioParamResponseE == null) {
            return null;
        }
        v vVar = new v();
        vVar.f272630a = iPCAudioParamResponseE.f141806d;
        vVar.f272631b = iPCAudioParamResponseE.f141807e;
        vVar.f272632c = iPCAudioParamResponseE.f141808f;
        vVar.f272634e = iPCAudioParamResponseE.f141810h;
        vVar.f272635f = iPCAudioParamResponseE.f141809g;
        vVar.f272633d = iPCAudioParamResponseE.f141811i;
        vVar.f272636g = iPCAudioParamResponseE.f141812m;
        return vVar;
    }

    public static boolean d() {
        return ka3.b.c(c.class) != null;
    }

    public static void e(String str, ba3.a aVar) {
        if (!d()) {
            m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
            return;
        }
        ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
        String strA = o.a(str);
        ia3.b bVarDa = o2.da();
        long j16 = aVar.f13907d;
        bVarDa.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("wifiDownloadedLength", Long.valueOf(j16));
        m2.j("MicroMsg.Music.MusicStorage", "update raw=%d musicId=%s wifiDownloadedLength=%d", Integer.valueOf(bVarDa.f268928e.e("Music", contentValues, "musicId=?", new String[]{strA})), strA, Long.valueOf(j16));
        ia3.a aVar2 = (ia3.a) ((on0.f) bVarDa.f268927d).get(strA);
        if (aVar2 != null) {
            aVar2.field_wifiDownloadedLength = j16;
        }
        ia3.b bVarDa2 = o2.da();
        int i16 = aVar.f13908e;
        bVarDa2.getClass();
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("wifiEndFlag", Integer.valueOf(i16));
        m2.j("MicroMsg.Music.MusicStorage", "update raw=%d musicId=%s wifiEndFlag=%d", Integer.valueOf(bVarDa2.f268928e.e("Music", contentValues2, "musicId=?", new String[]{strA})), strA, Integer.valueOf(i16));
        ia3.a aVar3 = (ia3.a) ((on0.f) bVarDa2.f268927d).get(strA);
        if (aVar3 != null) {
            aVar3.field_wifiEndFlag = i16;
        }
        ia3.b bVarDa3 = o2.da();
        long j17 = aVar.f13909f;
        bVarDa3.getClass();
        ContentValues contentValues3 = new ContentValues();
        contentValues3.put("songWifiFileLength", Long.valueOf(j17));
        m2.j("MicroMsg.Music.MusicStorage", "update raw=%d musicId=%s songWifiFileLength=%d", Integer.valueOf(bVarDa3.f268928e.e("Music", contentValues3, "musicId=?", new String[]{strA})), strA, Long.valueOf(j17));
        ia3.a aVar4 = (ia3.a) ((on0.f) bVarDa3.f268927d).get(strA);
        if (aVar4 != null) {
            aVar4.field_songWifiFileLength = j17;
        }
        ia3.b bVarDa4 = o2.da();
        long j18 = aVar.f13904a;
        bVarDa4.getClass();
        ContentValues contentValues4 = new ContentValues();
        contentValues4.put("downloadedLength", Long.valueOf(j18));
        m2.j("MicroMsg.Music.MusicStorage", "update raw=%d musicId=%s downloadedLength=%d", Integer.valueOf(bVarDa4.f268928e.e("Music", contentValues4, "musicId=?", new String[]{strA})), strA, Long.valueOf(j18));
        ia3.a aVar5 = (ia3.a) ((on0.f) bVarDa4.f268927d).get(strA);
        if (aVar5 != null) {
            aVar5.field_downloadedLength = j18;
        }
        ia3.b bVarDa5 = o2.da();
        int i17 = aVar.f13906c;
        bVarDa5.getClass();
        ContentValues contentValues5 = new ContentValues();
        contentValues5.put("endFlag", Integer.valueOf(i17));
        m2.j("MicroMsg.Music.MusicStorage", "update raw=%d musicId=%s endFlag=%d", Integer.valueOf(bVarDa5.f268928e.e("Music", contentValues5, "musicId=?", new String[]{strA})), strA, Integer.valueOf(i17));
        ia3.a aVar6 = (ia3.a) ((on0.f) bVarDa5.f268927d).get(strA);
        if (aVar6 != null) {
            aVar6.field_endFlag = i17;
        }
        ia3.b bVarDa6 = o2.da();
        long j19 = aVar.f13905b;
        bVarDa6.getClass();
        ContentValues contentValues6 = new ContentValues();
        contentValues6.put("songFileLength", Long.valueOf(j19));
        m2.j("MicroMsg.Music.MusicStorage", "update raw=%d musicId=%s songFileLength=%d", Integer.valueOf(bVarDa6.f268928e.e("Music", contentValues6, "musicId=?", new String[]{strA})), strA, Long.valueOf(j19));
        ia3.a aVar7 = (ia3.a) ((on0.f) bVarDa6.f268927d).get(strA);
        if (aVar7 != null) {
            aVar7.field_songFileLength = j19;
        }
    }

    public static void f(String str, String str2) {
        if (!d()) {
            m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
            return;
        }
        ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
        String strA = o.a(str);
        ia3.b bVarDa = o2.da();
        bVarDa.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("mimetype", str2);
        bVarDa.f268928e.e("Music", contentValues, "musicId=?", new String[]{strA});
        ia3.a aVar = (ia3.a) ((on0.f) bVarDa.f268927d).get(strA);
        if (aVar != null) {
            aVar.field_mimetype = str2;
        }
    }

    public static void g(String str, byte[] bArr) {
        if (!d()) {
            m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
        } else {
            ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
            n.k(str, bArr);
        }
    }
}
