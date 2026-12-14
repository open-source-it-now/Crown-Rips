.class public La6/b;
.super La6/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private c:Ljava/lang/String;

.field private d:Ljava/util/Map;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0}, La6/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La6/b;->c:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La6/b;->d:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, La6/b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, La6/b;->d:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method
