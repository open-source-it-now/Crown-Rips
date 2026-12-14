.class public final Lcom/facebook/react/fabric/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/bridge/ReactMarker$FabricMarkerListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/fabric/b$a;,
        Lcom/facebook/react/fabric/b$b;,
        Lcom/facebook/react/fabric/b$c;,
        Lcom/facebook/react/fabric/b$d;
    }
.end annotation


# static fields
.field private static final c:Lcom/facebook/react/fabric/b$a;

.field public static final d:Lcom/facebook/react/fabric/h;

.field public static final e:Lcom/facebook/react/fabric/h;

.field public static final f:Lcom/facebook/react/fabric/h;

.field public static final g:Lcom/facebook/react/fabric/h;

.field public static final h:Lcom/facebook/react/fabric/h;


# instance fields
.field private final a:Ljava/util/Map;

.field private final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/fabric/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/fabric/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/fabric/b;->c:Lcom/facebook/react/fabric/b$a;

    .line 8
    .line 9
    new-instance v0, Lcom/facebook/react/fabric/h;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/facebook/react/fabric/h;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/facebook/react/fabric/b;->d:Lcom/facebook/react/fabric/h;

    .line 15
    .line 16
    new-instance v0, Lcom/facebook/react/fabric/h;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/facebook/react/fabric/h;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/facebook/react/fabric/b;->e:Lcom/facebook/react/fabric/h;

    .line 22
    .line 23
    new-instance v0, Lcom/facebook/react/fabric/h;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/facebook/react/fabric/h;-><init>()V

    .line 26
    .line 27
    .line 28
    sput-object v0, Lcom/facebook/react/fabric/b;->f:Lcom/facebook/react/fabric/h;

    .line 29
    .line 30
    new-instance v0, Lcom/facebook/react/fabric/h;

    .line 31
    .line 32
    invoke-direct {v0}, Lcom/facebook/react/fabric/h;-><init>()V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/facebook/react/fabric/b;->g:Lcom/facebook/react/fabric/h;

    .line 36
    .line 37
    new-instance v0, Lcom/facebook/react/fabric/h;

    .line 38
    .line 39
    invoke-direct {v0}, Lcom/facebook/react/fabric/h;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lcom/facebook/react/fabric/b;->h:Lcom/facebook/react/fabric/h;

    .line 43
    .line 44
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/facebook/react/fabric/b;->a:Ljava/util/Map;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/facebook/react/fabric/b;->b:Ljava/util/List;

    .line 17
    .line 18
    return-void
.end method

.method private final b(Lcom/facebook/react/fabric/b$c;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/facebook/react/fabric/b;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/facebook/react/fabric/b$b;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lcom/facebook/react/fabric/b$b;->a(Lcom/facebook/react/fabric/b$c;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/fabric/b$b;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/facebook/react/fabric/b;->b:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(Lcom/facebook/react/fabric/b$b;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/facebook/react/fabric/b;->b:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public logFabricMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;IJ)V
    .locals 8

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move-wide v5, p4

    .line 1
    invoke-virtual/range {v1 .. v7}, Lcom/facebook/react/fabric/b;->logFabricMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;IJI)V

    return-void
.end method

.method public logFabricMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;IJI)V
    .locals 2

    const-string p2, "name"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object p2, Lcom/facebook/react/fabric/b;->c:Lcom/facebook/react/fabric/b$a;

    invoke-static {p2, p1}, Lcom/facebook/react/fabric/b$a;->a(Lcom/facebook/react/fabric/b$a;Lcom/facebook/react/bridge/ReactMarkerConstants;)Z

    move-result p2

    if-eqz p2, :cond_2

    .line 3
    iget-object p2, p0, Lcom/facebook/react/fabric/b;->a:Ljava/util/Map;

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/facebook/react/fabric/b$c;

    if-nez p2, :cond_0

    .line 4
    new-instance p2, Lcom/facebook/react/fabric/b$c;

    invoke-direct {p2, p3}, Lcom/facebook/react/fabric/b$c;-><init>(I)V

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/facebook/react/fabric/b;->a:Ljava/util/Map;

    invoke-interface {v1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    :cond_0
    new-instance v0, Lcom/facebook/react/fabric/b$d;

    invoke-direct {v0, p4, p5, p6}, Lcom/facebook/react/fabric/b$d;-><init>(JI)V

    invoke-virtual {p2, p1, v0}, Lcom/facebook/react/fabric/b$c;->a(Lcom/facebook/react/bridge/ReactMarkerConstants;Lcom/facebook/react/fabric/b$d;)V

    .line 7
    sget-object p6, Lcom/facebook/react/bridge/ReactMarkerConstants;->FABRIC_BATCH_EXECUTION_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    if-eq p1, p6, :cond_1

    .line 8
    sget-object p6, Lcom/facebook/react/bridge/ReactMarkerConstants;->FABRIC_UPDATE_UI_MAIN_THREAD_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    if-ne p1, p6, :cond_2

    :cond_1
    const-wide/16 v0, 0x0

    cmp-long p1, p4, v0

    if-lez p1, :cond_2

    .line 9
    invoke-direct {p0, p2}, Lcom/facebook/react/fabric/b;->b(Lcom/facebook/react/fabric/b$c;)V

    .line 10
    iget-object p0, p0, Lcom/facebook/react/fabric/b;->a:Ljava/util/Map;

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-void
.end method
