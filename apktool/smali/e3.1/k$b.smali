.class public abstract Le3/k$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x404
    name = "b"
.end annotation


# instance fields
.field private a:Ljava/lang/Object;

.field final synthetic b:Le3/k;


# direct methods
.method public constructor <init>(Le3/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le3/k$b;->b:Le3/k;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le3/k;->g:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p1, p0, Le3/k$b;->a:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/Object;Z)Z
.end method

.method public abstract b(Ljava/lang/Object;)Le3/a;
.end method

.method public c()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/k$b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method
