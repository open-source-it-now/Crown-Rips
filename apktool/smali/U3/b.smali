.class public final LU3/b;
.super LX2/b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU3/b$a;
    }
.end annotation


# static fields
.field public static final D:LU3/b$a;


# instance fields
.field private final B:Lcom/facebook/react/bridge/ReadableMap;

.field private final C:LU3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LU3/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LU3/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LU3/b;->D:LU3/b$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(LX2/c;Lcom/facebook/react/bridge/ReadableMap;LU3/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LX2/b;-><init>(LX2/c;)V

    .line 3
    iput-object p2, p0, LU3/b;->B:Lcom/facebook/react/bridge/ReadableMap;

    .line 4
    iput-object p3, p0, LU3/b;->C:LU3/a;

    return-void
.end method

.method public synthetic constructor <init>(LX2/c;Lcom/facebook/react/bridge/ReadableMap;LU3/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LU3/b;-><init>(LX2/c;Lcom/facebook/react/bridge/ReadableMap;LU3/a;)V

    return-void
.end method


# virtual methods
.method public final A()LU3/a;
    .locals 0

    .line 1
    iget-object p0, p0, LU3/b;->C:LU3/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final B()Lcom/facebook/react/bridge/ReadableMap;
    .locals 0

    .line 1
    iget-object p0, p0, LU3/b;->B:Lcom/facebook/react/bridge/ReadableMap;

    .line 2
    .line 3
    return-object p0
.end method
