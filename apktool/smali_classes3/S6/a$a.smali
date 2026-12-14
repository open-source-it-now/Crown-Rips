.class LS6/a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LA6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS6/a;->f(LS6/a;LV6/s;[Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LV6/s;


# direct methods
.method constructor <init>(LV6/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS6/a$a;->a:LV6/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LS6/a$a;->a:LV6/s;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, LV6/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public resolve(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LS6/a$a;->a:LV6/s;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LV6/s;->resolve(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
