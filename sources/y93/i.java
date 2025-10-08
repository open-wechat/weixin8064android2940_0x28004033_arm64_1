package y93;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes9.dex */
public class i {

    /* renamed from: a */
    public RandomAccessFile f433260a = null;

    /* renamed from: b */
    public final String f433261b;

    public i(String str) {
        String strD = pa3.c.d(str);
        this.f433261b = strD;
        m2.j("MicroMsg.Music.PieceFileCache", "PieceFileCache mUrl:%s, fileName:%s,", str, strD);
    }

    public static void a(String str) {
        Logger.i("MicroMsg.Music.PieceFileCache", "deleteFile, fileName:" + str);
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m()) {
            Logger.e("MicroMsg.Music.PieceFileCache", "file not exist, delete piece File fail");
        } else {
            Logger.i("MicroMsg.Music.PieceFileCache", "delete the piece File");
            r6Var.l();
        }
    }

    public static boolean b(String str) {
        Logger.i("MicroMsg.Music.PieceFileCache", "existFileByUrl");
        String strD = pa3.c.d(str);
        Logger.i("MicroMsg.Music.PieceFileCache", "existFile, fileName:" + strD);
        z7 z7VarA = z7.a(strD);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        boolean zB = z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false;
        m2.j("MicroMsg.Music.PieceFileCache", "the piece File exist:%b", Boolean.valueOf(zB));
        return zB;
    }

    public static long c(String str) {
        r6 r6Var = new r6(pa3.c.d(str));
        if (r6Var.m()) {
            return r6Var.z();
        }
        return -1L;
    }

    public synchronized int d() {
        RandomAccessFile randomAccessFile = this.f433260a;
        if (randomAccessFile == null) {
            Logger.e("MicroMsg.Music.PieceFileCache", "getLength error, randomAccessFile is null");
            return -1;
        }
        try {
            return (int) randomAccessFile.length();
        } catch (IOException e16) {
            Logger.e("MicroMsg.Music.PieceFileCache", "Error get length of file , err %s", "" + e16.getMessage());
            return -1;
        }
    }

    public synchronized boolean e(byte[] bArr, long j16, int i16) {
        if (i16 == 0) {
            Logger.e("MicroMsg.Music.PieceFileCache", "write error, length == 0");
            return false;
        }
        RandomAccessFile randomAccessFile = this.f433260a;
        if (randomAccessFile == null) {
            Logger.e("MicroMsg.Music.PieceFileCache", "write error, randomAccessFile is null");
            return false;
        }
        try {
            randomAccessFile.seek(j16);
            this.f433260a.write(bArr, 0, i16);
            return true;
        } catch (IOException unused) {
            Logger.e("MicroMsg.Music.PieceFileCache", String.format("Error writing %d bytes to from buffer with size %d", Integer.valueOf(i16), Integer.valueOf(bArr.length)));
            return false;
        }
    }
}
