.class public final Le3/s$d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Le3/v$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le3/s;->a(Le3/s$b;Le3/s$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Le3/s$a;

.field final synthetic b:Le3/s$b;


# direct methods
.method constructor <init>(Le3/s$a;Le3/s$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le3/s$d;->a:Le3/s$a;

    .line 2
    .line 3
    iput-object p2, p0, Le3/s$d;->b:Le3/s$b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Le3/s$d;->a:Le3/s$a;

    .line 2
    .line 3
    iget-object p0, p0, Le3/s$d;->b:Le3/s$b;

    .line 4
    .line 5
    invoke-static {p0}, Le3/s;->g(Le3/s$b;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-interface {v0, p0}, Le3/s$a;->a(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
