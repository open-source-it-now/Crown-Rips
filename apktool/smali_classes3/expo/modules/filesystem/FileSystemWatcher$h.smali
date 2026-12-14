.class public final Lexpo/modules/filesystem/FileSystemWatcher$h;
.super Landroid/os/FileObserver;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/filesystem/FileSystemWatcher;->start()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lexpo/modules/filesystem/FileSystemWatcher;


# direct methods
.method constructor <init>(Lexpo/modules/filesystem/FileSystemWatcher;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/filesystem/FileSystemWatcher$h;->a:Lexpo/modules/filesystem/FileSystemWatcher;

    .line 2
    .line 3
    const/16 p1, 0xfc2

    .line 4
    .line 5
    invoke-direct {p0, p2, p1}, Landroid/os/FileObserver;-><init>(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onEvent(ILjava/lang/String;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/FileSystemWatcher$h;->a:Lexpo/modules/filesystem/FileSystemWatcher;

    .line 2
    .line 3
    new-instance v0, Lexpo/modules/filesystem/FileSystemWatcher$e;

    .line 4
    .line 5
    invoke-static {p1}, Lexpo/modules/filesystem/FileSystemWatcher$f;->b(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p1, p2, v1}, Lexpo/modules/filesystem/FileSystemWatcher$e;-><init>(ILjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p0, v0}, Lexpo/modules/filesystem/FileSystemWatcher;->k1(Lexpo/modules/filesystem/FileSystemWatcher;Lexpo/modules/filesystem/FileSystemWatcher$e;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
