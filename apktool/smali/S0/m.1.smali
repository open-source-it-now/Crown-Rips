.class public final synthetic LS0/m;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljava/io/InputStream;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/io/InputStream;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS0/m;->a:Ljava/io/InputStream;

    .line 5
    .line 6
    iput-object p2, p0, LS0/m;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LS0/m;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    iget-object p0, p0, LS0/m;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, p0}, LS0/u;->f(Ljava/io/InputStream;Ljava/lang/String;)LS0/U;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
