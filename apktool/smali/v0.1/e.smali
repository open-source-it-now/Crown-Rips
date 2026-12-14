.class public final synthetic Lv0/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/database/DatabaseErrorHandler;


# instance fields
.field public final synthetic a:Lu0/h$a;

.field public final synthetic b:Lv0/d$b;


# direct methods
.method public synthetic constructor <init>(Lu0/h$a;Lv0/d$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv0/e;->a:Lu0/h$a;

    .line 5
    .line 6
    iput-object p2, p0, Lv0/e;->b:Lv0/d$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCorruption(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/e;->a:Lu0/h$a;

    .line 2
    .line 3
    iget-object p0, p0, Lv0/e;->b:Lv0/d$b;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lv0/d$c;->c(Lu0/h$a;Lv0/d$b;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
