.class public final LG3/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LG3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG3/h;

    .line 2
    .line 3
    invoke-direct {v0}, LG3/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG3/h;->a:LG3/h;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a(II)Lcom/facebook/react/fabric/mounting/mountitems/MountItem;
    .locals 1

    .line 1
    new-instance v0, LG3/b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LG3/b;-><init>(II)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final b(IIILcom/facebook/react/bridge/ReadableArray;)LG3/c;
    .locals 1

    .line 1
    const-string v0, "commandArgs"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LG3/d;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2, p3}, LG3/d;-><init>(IIILcom/facebook/react/bridge/ReadableArray;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final c(IILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)LG3/c;
    .locals 1

    .line 1
    const-string v0, "commandId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "commandArgs"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LG3/e;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, LG3/e;-><init>(IILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final d(I[I[Ljava/lang/Object;I)Lcom/facebook/react/fabric/mounting/mountitems/MountItem;
    .locals 1

    .line 1
    const-string v0, "intBuf"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "objBuf"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LG3/g;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, LG3/g;-><init>(I[I[Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final e(IILjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/uimanager/W;Z)Lcom/facebook/react/fabric/mounting/mountitems/MountItem;
    .locals 8

    .line 1
    const-string v0, "component"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "props"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, LG3/i;

    .line 12
    .line 13
    move v2, p0

    .line 14
    move v3, p1

    .line 15
    move-object v4, p2

    .line 16
    move-object v5, p3

    .line 17
    move-object v6, p4

    .line 18
    move v7, p5

    .line 19
    invoke-direct/range {v1 .. v7}, LG3/i;-><init>(IILjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/uimanager/W;Z)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method public static final f(III)Lcom/facebook/react/fabric/mounting/mountitems/MountItem;
    .locals 1

    .line 1
    new-instance v0, LG3/k;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LG3/k;-><init>(III)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
