package yy0;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lyy0/h;", "Lcom/tencent/mm/protobuf/f;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "plugin-comm.api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class h<T extends com.tencent.mm.protobuf.f> {

    /* renamed from: a */
    public final String f440419a = "MicroMsg.BaseProtoPage";

    /* renamed from: b */
    public String f440420b;

    public final void a() {
        String str = this.f440420b;
        if (str == null) {
            kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            throw null;
        }
        if (!x8.K0(str)) {
            synchronized (this) {
                String str2 = this.f440420b;
                if (str2 == null) {
                    kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                    throw null;
                }
                w6.h(str2);
            }
            return;
        }
        String str3 = this.f440419a;
        StringBuilder sb6 = new StringBuilder("file path [");
        String str4 = this.f440420b;
        if (str4 == null) {
            kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            throw null;
        }
        sb6.append(str4);
        sb6.append("] is invalid!");
        m2.e(str3, sb6.toString(), null);
    }

    public final LinkedList b() {
        String str = this.f440420b;
        if (str == null) {
            kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            throw null;
        }
        if (x8.K0(str)) {
            m2.e(this.f440419a, "file path [%s] is invalid!", null);
            return null;
        }
        synchronized (this) {
            String str2 = this.f440420b;
            if (str2 == null) {
                kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                throw null;
            }
            if (!w6.k(str2)) {
                String str3 = this.f440419a;
                StringBuilder sb6 = new StringBuilder("file ");
                String str4 = this.f440420b;
                if (str4 == null) {
                    kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                    throw null;
                }
                sb6.append(str4);
                sb6.append(" is not exist!");
                m2.j(str3, sb6.toString(), null);
                return null;
            }
            try {
                String str5 = this.f440420b;
                if (str5 == null) {
                    kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                    throw null;
                }
                if (str5 == null) {
                    kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                    throw null;
                }
                byte[] bArrO = w6.O(str5, 0, (int) w6.l(str5));
                il5.a aVar = new il5.a();
                hl5.a aVar2 = new hl5.a(bArrO, aVar);
                LinkedList<byte[]> linkedListJ = aVar2.j(aVar2.a());
                LinkedList linkedList = new LinkedList();
                for (byte[] bArr : linkedListJ) {
                    Type genericSuperclass = getClass().getGenericSuperclass();
                    kotlin.jvm.internal.o.e(genericSuperclass, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                    Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
                    kotlin.jvm.internal.o.e(type, "null cannot be cast to non-null type java.lang.Class<*>");
                    Object objNewInstance = ((Class) type).newInstance();
                    kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type T of com.tencent.mm.platformtools.BaseProtoPage.readFromFile$lambda$2$lambda$1");
                    com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) objNewInstance;
                    kotlin.jvm.internal.o.d(bArr);
                    hl5.a aVar3 = new hl5.a(bArr, aVar);
                    for (boolean zPopulateBuilderWithField = true; zPopulateBuilderWithField; zPopulateBuilderWithField = fVar.populateBuilderWithField(aVar3, fVar, com.tencent.mm.protobuf.f.getNextFieldNumber(aVar3))) {
                    }
                    linkedList.add(fVar);
                }
                String str6 = this.f440419a;
                StringBuilder sb7 = new StringBuilder();
                sb7.append("read ");
                sb7.append(linkedList.size());
                sb7.append(" items (total size ");
                sb7.append(bArrO.length);
                sb7.append(") from file ");
                String str7 = this.f440420b;
                if (str7 == null) {
                    kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                    throw null;
                }
                sb7.append(str7);
                m2.j(str6, sb7.toString(), null);
                return linkedList;
            } catch (Exception e16) {
                m2.e(this.f440419a, "parse proto from file occur error: " + e16.getMessage(), null);
                return null;
            }
        }
    }

    public final void c(LinkedList dataList) {
        int iG;
        String str;
        StringBuilder sb6;
        String str2;
        kotlin.jvm.internal.o.g(dataList, "dataList");
        String str3 = this.f440420b;
        if (str3 == null) {
            kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            throw null;
        }
        if (x8.K0(str3)) {
            m2.e(this.f440419a, "file path [%s] is invalid!", null);
            return;
        }
        synchronized (this) {
            String str4 = this.f440420b;
            if (str4 == null) {
                kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                throw null;
            }
            r6 r6Var = new r6(str4);
            if (!w6.k(r6Var.q())) {
                w6.v(r6Var.q());
            }
            String str5 = this.f440420b;
            if (str5 == null) {
                kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                throw null;
            }
            if (!w6.k(str5)) {
                String str6 = this.f440419a;
                StringBuilder sb7 = new StringBuilder("create new file ");
                String str7 = this.f440420b;
                if (str7 == null) {
                    kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                    throw null;
                }
                sb7.append(str7);
                m2.j(str6, sb7.toString(), null);
                String str8 = this.f440420b;
                if (str8 == null) {
                    kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                    throw null;
                }
                w6.e(str8);
            }
            try {
                iG = gl5.a.g(1, 8, dataList);
                str = this.f440419a;
                sb6 = new StringBuilder("write ");
                sb6.append(dataList.size());
                sb6.append(" items (total size ");
                sb6.append(iG);
                sb6.append(") to file ");
                str2 = this.f440420b;
            } catch (IOException e16) {
                String str9 = this.f440419a;
                StringBuilder sb8 = new StringBuilder("write to file ");
                String str10 = this.f440420b;
                if (str10 == null) {
                    kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                    throw null;
                }
                sb8.append(str10);
                sb8.append(" occur error: ");
                sb8.append(e16.getMessage());
                m2.e(str9, sb8.toString(), null);
            }
            if (str2 == null) {
                kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                throw null;
            }
            sb6.append(str2);
            m2.j(str, sb6.toString(), null);
            byte[] bArr = new byte[iG];
            new ll5.a(bArr).g(1, 8, dataList);
            String str11 = this.f440420b;
            if (str11 == null) {
                kotlin.jvm.internal.o.o(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
                throw null;
            }
            w6.T(str11, bArr, 0, iG);
        }
    }
}
