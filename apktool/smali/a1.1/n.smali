.class public La1/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements La1/c;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:LZ0/o;


# direct methods
.method public constructor <init>(Ljava/lang/String;LZ0/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La1/n;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La1/n;->b:LZ0/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LS0/L;LS0/k;Lb1/b;)LU0/c;
    .locals 0

    .line 1
    new-instance p2, LU0/q;

    .line 2
    .line 3
    invoke-direct {p2, p1, p3, p0}, LU0/q;-><init>(LS0/L;Lb1/b;La1/n;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method

.method public b()LZ0/o;
    .locals 0

    .line 1
    iget-object p0, p0, La1/n;->b:LZ0/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, La1/n;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
