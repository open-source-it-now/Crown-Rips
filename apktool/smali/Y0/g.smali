.class public LY0/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final b:LY0/g;


# instance fields
.field private final a:Landroidx/collection/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY0/g;

    .line 2
    .line 3
    invoke-direct {v0}, LY0/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY0/g;->b:LY0/g;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/collection/k;

    .line 5
    .line 6
    const/16 v1, 0x14

    .line 7
    .line 8
    invoke-direct {v0, v1}, Landroidx/collection/k;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LY0/g;->a:Landroidx/collection/k;

    .line 12
    .line 13
    return-void
.end method

.method public static b()LY0/g;
    .locals 1

    .line 1
    sget-object v0, LY0/g;->b:LY0/g;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/String;)LS0/k;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    iget-object p0, p0, LY0/g;->a:Landroidx/collection/k;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/collection/k;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LS0/k;

    .line 12
    .line 13
    return-object p0
.end method

.method public c(Ljava/lang/String;LS0/k;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p0, p0, LY0/g;->a:Landroidx/collection/k;

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Landroidx/collection/k;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method
