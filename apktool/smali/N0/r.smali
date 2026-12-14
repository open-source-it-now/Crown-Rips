.class public final LN0/r;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LN0/q;


# instance fields
.field private final a:Lq0/q;

.field private final b:Lq0/i;

.field private final c:Lq0/x;

.field private final d:Lq0/x;

.field private final e:Lq0/x;

.field private final f:Lq0/x;

.field private final g:Lq0/x;

.field private final h:Lq0/x;

.field private final i:Lq0/x;

.field private final j:Lq0/x;


# direct methods
.method public constructor <init>(Lq0/q;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN0/r;->a:Lq0/q;

    .line 5
    .line 6
    new-instance v0, LN0/r$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LN0/r$a;-><init>(LN0/r;Lq0/q;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LN0/r;->b:Lq0/i;

    .line 12
    .line 13
    new-instance v0, LN0/r$b;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, LN0/r$b;-><init>(LN0/r;Lq0/q;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LN0/r;->c:Lq0/x;

    .line 19
    .line 20
    new-instance v0, LN0/r$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LN0/r$c;-><init>(LN0/r;Lq0/q;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LN0/r;->d:Lq0/x;

    .line 26
    .line 27
    new-instance v0, LN0/r$d;

    .line 28
    .line 29
    invoke-direct {v0, p0, p1}, LN0/r$d;-><init>(LN0/r;Lq0/q;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LN0/r;->e:Lq0/x;

    .line 33
    .line 34
    new-instance v0, LN0/r$e;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1}, LN0/r$e;-><init>(LN0/r;Lq0/q;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, LN0/r;->f:Lq0/x;

    .line 40
    .line 41
    new-instance v0, LN0/r$f;

    .line 42
    .line 43
    invoke-direct {v0, p0, p1}, LN0/r$f;-><init>(LN0/r;Lq0/q;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, LN0/r;->g:Lq0/x;

    .line 47
    .line 48
    new-instance v0, LN0/r$g;

    .line 49
    .line 50
    invoke-direct {v0, p0, p1}, LN0/r$g;-><init>(LN0/r;Lq0/q;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, LN0/r;->h:Lq0/x;

    .line 54
    .line 55
    new-instance v0, LN0/r$h;

    .line 56
    .line 57
    invoke-direct {v0, p0, p1}, LN0/r$h;-><init>(LN0/r;Lq0/q;)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, LN0/r;->i:Lq0/x;

    .line 61
    .line 62
    new-instance v0, LN0/r$i;

    .line 63
    .line 64
    invoke-direct {v0, p0, p1}, LN0/r$i;-><init>(LN0/r;Lq0/q;)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, LN0/r;->j:Lq0/x;

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/r;->c:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lu0/i;->c1(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-interface {v0, v1, p1}, Lu0/i;->M(ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 23
    .line 24
    invoke-virtual {p1}, Lq0/q;->e()V

    .line 25
    .line 26
    .line 27
    :try_start_0
    invoke-interface {v0}, Lu0/k;->R()I

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 31
    .line 32
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 36
    .line 37
    invoke-virtual {p1}, Lq0/q;->i()V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, LN0/r;->c:Lq0/x;

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    iget-object v1, p0, LN0/r;->a:Lq0/q;

    .line 48
    .line 49
    invoke-virtual {v1}, Lq0/q;->i()V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, LN0/r;->c:Lq0/x;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public varargs b(Landroidx/work/w;[Ljava/lang/String;)I
    .locals 4

    .line 1
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ls0/d;->b()Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "UPDATE workspec SET state="

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "?"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, " WHERE id IN ("

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    array-length v1, p2

    .line 26
    invoke-static {v0, v1}, Ls0/d;->a(Ljava/lang/StringBuilder;I)V

    .line 27
    .line 28
    .line 29
    const-string v1, ")"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, LN0/r;->a:Lq0/q;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Lq0/q;->f(Ljava/lang/String;)Lu0/k;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {p1}, LN0/v;->j(Landroidx/work/w;)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    int-to-long v1, p1

    .line 49
    const/4 p1, 0x1

    .line 50
    invoke-interface {v0, p1, v1, v2}, Lu0/i;->q0(IJ)V

    .line 51
    .line 52
    .line 53
    array-length p1, p2

    .line 54
    const/4 v1, 0x2

    .line 55
    const/4 v2, 0x0

    .line 56
    :goto_0
    if-ge v2, p1, :cond_1

    .line 57
    .line 58
    aget-object v3, p2, v2

    .line 59
    .line 60
    if-nez v3, :cond_0

    .line 61
    .line 62
    invoke-interface {v0, v1}, Lu0/i;->c1(I)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_0
    invoke-interface {v0, v1, v3}, Lu0/i;->M(ILjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 70
    .line 71
    add-int/lit8 v2, v2, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 75
    .line 76
    invoke-virtual {p1}, Lq0/q;->e()V

    .line 77
    .line 78
    .line 79
    :try_start_0
    invoke-interface {v0}, Lu0/k;->R()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iget-object p2, p0, LN0/r;->a:Lq0/q;

    .line 84
    .line 85
    invoke-virtual {p2}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    .line 88
    iget-object p0, p0, LN0/r;->a:Lq0/q;

    .line 89
    .line 90
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 91
    .line 92
    .line 93
    return p1

    .line 94
    :catchall_0
    move-exception p1

    .line 95
    iget-object p0, p0, LN0/r;->a:Lq0/q;

    .line 96
    .line 97
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 98
    .line 99
    .line 100
    throw p1
.end method

.method public c(Ljava/lang/String;J)I
    .locals 2

    .line 1
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/r;->h:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p2, p3}, Lu0/i;->q0(IJ)V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x2

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    invoke-interface {v0, p2}, Lu0/i;->c1(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v0, p2, p1}, Lu0/i;->M(ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 27
    .line 28
    invoke-virtual {p1}, Lq0/q;->e()V

    .line 29
    .line 30
    .line 31
    :try_start_0
    invoke-interface {v0}, Lu0/k;->R()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iget-object p2, p0, LN0/r;->a:Lq0/q;

    .line 36
    .line 37
    invoke-virtual {p2}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, LN0/r;->a:Lq0/q;

    .line 41
    .line 42
    invoke-virtual {p2}, Lq0/q;->i()V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, LN0/r;->h:Lq0/x;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 48
    .line 49
    .line 50
    return p1

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    iget-object p2, p0, LN0/r;->a:Lq0/q;

    .line 53
    .line 54
    invoke-virtual {p2}, Lq0/q;->i()V

    .line 55
    .line 56
    .line 57
    iget-object p0, p0, LN0/r;->h:Lq0/x;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public d(Ljava/lang/String;)Ljava/util/List;
    .locals 5

    .line 1
    const-string v0, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lq0/u;->c1(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0, v1, p1}, Lq0/u;->M(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 18
    .line 19
    invoke-virtual {p1}, Lq0/q;->d()V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LN0/r;->a:Lq0/q;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {p0, v0, p1, v1}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :try_start_0
    const-string p1, "id"

    .line 31
    .line 32
    invoke-static {p0, p1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const-string v1, "state"

    .line 37
    .line 38
    invoke-static {p0, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    new-instance v2, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 49
    .line 50
    .line 51
    :goto_1
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    new-instance v3, LN0/p$b;

    .line 58
    .line 59
    invoke-direct {v3}, LN0/p$b;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    iput-object v4, v3, LN0/p$b;->a:Ljava/lang/String;

    .line 67
    .line 68
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    invoke-static {v4}, LN0/v;->g(I)Landroidx/work/w;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    iput-object v4, v3, LN0/p$b;->b:Landroidx/work/w;

    .line 77
    .line 78
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    goto :goto_2

    .line 84
    :cond_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 88
    .line 89
    .line 90
    return-object v2

    .line 91
    :goto_2
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 95
    .line 96
    .line 97
    throw p1
.end method

.method public e(J)Ljava/util/List;
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v1, v2}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    move-wide/from16 v3, p1

    .line 11
    .line 12
    invoke-virtual {v1, v2, v3, v4}, Lq0/u;->q0(IJ)V

    .line 13
    .line 14
    .line 15
    iget-object v3, v0, LN0/r;->a:Lq0/q;

    .line 16
    .line 17
    invoke-virtual {v3}, Lq0/q;->d()V

    .line 18
    .line 19
    .line 20
    iget-object v0, v0, LN0/r;->a:Lq0/q;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-static {v0, v1, v4, v3}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    :try_start_0
    const-string v0, "required_network_type"

    .line 29
    .line 30
    invoke-static {v3, v0}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const-string v5, "requires_charging"

    .line 35
    .line 36
    invoke-static {v3, v5}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    const-string v6, "requires_device_idle"

    .line 41
    .line 42
    invoke-static {v3, v6}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    const-string v7, "requires_battery_not_low"

    .line 47
    .line 48
    invoke-static {v3, v7}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    const-string v8, "requires_storage_not_low"

    .line 53
    .line 54
    invoke-static {v3, v8}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    const-string v9, "trigger_content_update_delay"

    .line 59
    .line 60
    invoke-static {v3, v9}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v9

    .line 64
    const-string v10, "trigger_max_content_delay"

    .line 65
    .line 66
    invoke-static {v3, v10}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    const-string v11, "content_uri_triggers"

    .line 71
    .line 72
    invoke-static {v3, v11}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    const-string v12, "id"

    .line 77
    .line 78
    invoke-static {v3, v12}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    const-string v13, "state"

    .line 83
    .line 84
    invoke-static {v3, v13}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v13

    .line 88
    const-string v14, "worker_class_name"

    .line 89
    .line 90
    invoke-static {v3, v14}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v14

    .line 94
    const-string v15, "input_merger_class_name"

    .line 95
    .line 96
    invoke-static {v3, v15}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v15

    .line 100
    const-string v2, "input"

    .line 101
    .line 102
    invoke-static {v3, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    const-string v4, "output"

    .line 107
    .line 108
    invoke-static {v3, v4}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 112
    move-object/from16 v16, v1

    .line 113
    .line 114
    :try_start_1
    const-string v1, "initial_delay"

    .line 115
    .line 116
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    move/from16 p1, v1

    .line 121
    .line 122
    const-string v1, "interval_duration"

    .line 123
    .line 124
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    move/from16 p2, v1

    .line 129
    .line 130
    const-string v1, "flex_duration"

    .line 131
    .line 132
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    move/from16 v17, v1

    .line 137
    .line 138
    const-string v1, "run_attempt_count"

    .line 139
    .line 140
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    move/from16 v18, v1

    .line 145
    .line 146
    const-string v1, "backoff_policy"

    .line 147
    .line 148
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    move/from16 v19, v1

    .line 153
    .line 154
    const-string v1, "backoff_delay_duration"

    .line 155
    .line 156
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    move/from16 v20, v1

    .line 161
    .line 162
    const-string v1, "period_start_time"

    .line 163
    .line 164
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    move/from16 v21, v1

    .line 169
    .line 170
    const-string v1, "minimum_retention_duration"

    .line 171
    .line 172
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    move/from16 v22, v1

    .line 177
    .line 178
    const-string v1, "schedule_requested_at"

    .line 179
    .line 180
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    move/from16 v23, v1

    .line 185
    .line 186
    const-string v1, "run_in_foreground"

    .line 187
    .line 188
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    move/from16 v24, v1

    .line 193
    .line 194
    const-string v1, "out_of_quota_policy"

    .line 195
    .line 196
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    move/from16 v25, v1

    .line 201
    .line 202
    new-instance v1, Ljava/util/ArrayList;

    .line 203
    .line 204
    move/from16 v26, v4

    .line 205
    .line 206
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 207
    .line 208
    .line 209
    move-result v4

    .line 210
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 211
    .line 212
    .line 213
    :goto_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    if-eqz v4, :cond_5

    .line 218
    .line 219
    invoke-interface {v3, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    move/from16 v27, v12

    .line 224
    .line 225
    invoke-interface {v3, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v12

    .line 229
    move/from16 v28, v14

    .line 230
    .line 231
    new-instance v14, Landroidx/work/c;

    .line 232
    .line 233
    invoke-direct {v14}, Landroidx/work/c;-><init>()V

    .line 234
    .line 235
    .line 236
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 237
    .line 238
    .line 239
    move-result v29

    .line 240
    move/from16 v30, v0

    .line 241
    .line 242
    invoke-static/range {v29 .. v29}, LN0/v;->e(I)Landroidx/work/n;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {v14, v0}, Landroidx/work/c;->k(Landroidx/work/n;)V

    .line 247
    .line 248
    .line 249
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_0

    .line 254
    .line 255
    const/4 v0, 0x1

    .line 256
    goto :goto_1

    .line 257
    :cond_0
    const/4 v0, 0x0

    .line 258
    :goto_1
    invoke-virtual {v14, v0}, Landroidx/work/c;->m(Z)V

    .line 259
    .line 260
    .line 261
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-eqz v0, :cond_1

    .line 266
    .line 267
    const/4 v0, 0x1

    .line 268
    goto :goto_2

    .line 269
    :cond_1
    const/4 v0, 0x0

    .line 270
    :goto_2
    invoke-virtual {v14, v0}, Landroidx/work/c;->n(Z)V

    .line 271
    .line 272
    .line 273
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_2

    .line 278
    .line 279
    const/4 v0, 0x1

    .line 280
    goto :goto_3

    .line 281
    :cond_2
    const/4 v0, 0x0

    .line 282
    :goto_3
    invoke-virtual {v14, v0}, Landroidx/work/c;->l(Z)V

    .line 283
    .line 284
    .line 285
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_3

    .line 290
    .line 291
    const/4 v0, 0x1

    .line 292
    goto :goto_4

    .line 293
    :cond_3
    const/4 v0, 0x0

    .line 294
    :goto_4
    invoke-virtual {v14, v0}, Landroidx/work/c;->o(Z)V

    .line 295
    .line 296
    .line 297
    move v0, v5

    .line 298
    move/from16 v29, v6

    .line 299
    .line 300
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 301
    .line 302
    .line 303
    move-result-wide v5

    .line 304
    invoke-virtual {v14, v5, v6}, Landroidx/work/c;->p(J)V

    .line 305
    .line 306
    .line 307
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 308
    .line 309
    .line 310
    move-result-wide v5

    .line 311
    invoke-virtual {v14, v5, v6}, Landroidx/work/c;->q(J)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getBlob(I)[B

    .line 315
    .line 316
    .line 317
    move-result-object v5

    .line 318
    invoke-static {v5}, LN0/v;->b([B)Landroidx/work/d;

    .line 319
    .line 320
    .line 321
    move-result-object v5

    .line 322
    invoke-virtual {v14, v5}, Landroidx/work/c;->j(Landroidx/work/d;)V

    .line 323
    .line 324
    .line 325
    new-instance v5, LN0/p;

    .line 326
    .line 327
    invoke-direct {v5, v4, v12}, LN0/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-interface {v3, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 331
    .line 332
    .line 333
    move-result v4

    .line 334
    invoke-static {v4}, LN0/v;->g(I)Landroidx/work/w;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    iput-object v4, v5, LN0/p;->b:Landroidx/work/w;

    .line 339
    .line 340
    invoke-interface {v3, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v4

    .line 344
    iput-object v4, v5, LN0/p;->d:Ljava/lang/String;

    .line 345
    .line 346
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 347
    .line 348
    .line 349
    move-result-object v4

    .line 350
    invoke-static {v4}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    iput-object v4, v5, LN0/p;->e:Landroidx/work/e;

    .line 355
    .line 356
    move/from16 v4, v26

    .line 357
    .line 358
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getBlob(I)[B

    .line 359
    .line 360
    .line 361
    move-result-object v6

    .line 362
    invoke-static {v6}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 363
    .line 364
    .line 365
    move-result-object v6

    .line 366
    iput-object v6, v5, LN0/p;->f:Landroidx/work/e;

    .line 367
    .line 368
    move/from16 v6, p1

    .line 369
    .line 370
    move/from16 p1, v7

    .line 371
    .line 372
    move v12, v8

    .line 373
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 374
    .line 375
    .line 376
    move-result-wide v7

    .line 377
    iput-wide v7, v5, LN0/p;->g:J

    .line 378
    .line 379
    move/from16 v7, p2

    .line 380
    .line 381
    move/from16 p2, v9

    .line 382
    .line 383
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 384
    .line 385
    .line 386
    move-result-wide v8

    .line 387
    iput-wide v8, v5, LN0/p;->h:J

    .line 388
    .line 389
    move v9, v6

    .line 390
    move/from16 v8, v17

    .line 391
    .line 392
    move/from16 v17, v7

    .line 393
    .line 394
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 395
    .line 396
    .line 397
    move-result-wide v6

    .line 398
    iput-wide v6, v5, LN0/p;->i:J

    .line 399
    .line 400
    move/from16 v6, v18

    .line 401
    .line 402
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 403
    .line 404
    .line 405
    move-result v7

    .line 406
    iput v7, v5, LN0/p;->k:I

    .line 407
    .line 408
    move/from16 v7, v19

    .line 409
    .line 410
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 411
    .line 412
    .line 413
    move-result v18

    .line 414
    move/from16 v19, v0

    .line 415
    .line 416
    invoke-static/range {v18 .. v18}, LN0/v;->d(I)Landroidx/work/a;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    iput-object v0, v5, LN0/p;->l:Landroidx/work/a;

    .line 421
    .line 422
    move/from16 v18, v6

    .line 423
    .line 424
    move/from16 v0, v20

    .line 425
    .line 426
    move/from16 v20, v7

    .line 427
    .line 428
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 429
    .line 430
    .line 431
    move-result-wide v6

    .line 432
    iput-wide v6, v5, LN0/p;->m:J

    .line 433
    .line 434
    move/from16 v6, v21

    .line 435
    .line 436
    move/from16 v21, v8

    .line 437
    .line 438
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 439
    .line 440
    .line 441
    move-result-wide v7

    .line 442
    iput-wide v7, v5, LN0/p;->n:J

    .line 443
    .line 444
    move/from16 v7, v22

    .line 445
    .line 446
    move/from16 v22, v9

    .line 447
    .line 448
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 449
    .line 450
    .line 451
    move-result-wide v8

    .line 452
    iput-wide v8, v5, LN0/p;->o:J

    .line 453
    .line 454
    move v9, v6

    .line 455
    move/from16 v8, v23

    .line 456
    .line 457
    move/from16 v23, v7

    .line 458
    .line 459
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 460
    .line 461
    .line 462
    move-result-wide v6

    .line 463
    iput-wide v6, v5, LN0/p;->p:J

    .line 464
    .line 465
    move/from16 v6, v24

    .line 466
    .line 467
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 468
    .line 469
    .line 470
    move-result v7

    .line 471
    if-eqz v7, :cond_4

    .line 472
    .line 473
    const/4 v7, 0x1

    .line 474
    goto :goto_5

    .line 475
    :cond_4
    const/4 v7, 0x0

    .line 476
    :goto_5
    iput-boolean v7, v5, LN0/p;->q:Z

    .line 477
    .line 478
    move/from16 v7, v25

    .line 479
    .line 480
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 481
    .line 482
    .line 483
    move-result v24

    .line 484
    move/from16 v25, v0

    .line 485
    .line 486
    invoke-static/range {v24 .. v24}, LN0/v;->f(I)Landroidx/work/q;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    iput-object v0, v5, LN0/p;->r:Landroidx/work/q;

    .line 491
    .line 492
    iput-object v14, v5, LN0/p;->j:Landroidx/work/c;

    .line 493
    .line 494
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 495
    .line 496
    .line 497
    move v0, v9

    .line 498
    move/from16 v9, p2

    .line 499
    .line 500
    move/from16 p2, v17

    .line 501
    .line 502
    move/from16 v17, v21

    .line 503
    .line 504
    move/from16 v21, v0

    .line 505
    .line 506
    move/from16 v26, v4

    .line 507
    .line 508
    move/from16 v24, v6

    .line 509
    .line 510
    move/from16 v5, v19

    .line 511
    .line 512
    move/from16 v19, v20

    .line 513
    .line 514
    move/from16 v20, v25

    .line 515
    .line 516
    move/from16 v14, v28

    .line 517
    .line 518
    move/from16 v6, v29

    .line 519
    .line 520
    move/from16 v0, v30

    .line 521
    .line 522
    move/from16 v25, v7

    .line 523
    .line 524
    move/from16 v7, p1

    .line 525
    .line 526
    move/from16 p1, v22

    .line 527
    .line 528
    move/from16 v22, v23

    .line 529
    .line 530
    move/from16 v23, v8

    .line 531
    .line 532
    move v8, v12

    .line 533
    move/from16 v12, v27

    .line 534
    .line 535
    goto/16 :goto_0

    .line 536
    .line 537
    :catchall_0
    move-exception v0

    .line 538
    goto :goto_6

    .line 539
    :cond_5
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 540
    .line 541
    .line 542
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 543
    .line 544
    .line 545
    return-object v1

    .line 546
    :catchall_1
    move-exception v0

    .line 547
    move-object/from16 v16, v1

    .line 548
    .line 549
    :goto_6
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 550
    .line 551
    .line 552
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 553
    .line 554
    .line 555
    throw v0
.end method

.method public f(I)Ljava/util/List;
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v1, v2}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    move/from16 v3, p1

    .line 11
    .line 12
    int-to-long v3, v3

    .line 13
    invoke-virtual {v1, v2, v3, v4}, Lq0/u;->q0(IJ)V

    .line 14
    .line 15
    .line 16
    iget-object v3, v0, LN0/r;->a:Lq0/q;

    .line 17
    .line 18
    invoke-virtual {v3}, Lq0/q;->d()V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, LN0/r;->a:Lq0/q;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-static {v0, v1, v4, v3}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    :try_start_0
    const-string v0, "required_network_type"

    .line 30
    .line 31
    invoke-static {v3, v0}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const-string v5, "requires_charging"

    .line 36
    .line 37
    invoke-static {v3, v5}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    const-string v6, "requires_device_idle"

    .line 42
    .line 43
    invoke-static {v3, v6}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    const-string v7, "requires_battery_not_low"

    .line 48
    .line 49
    invoke-static {v3, v7}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    const-string v8, "requires_storage_not_low"

    .line 54
    .line 55
    invoke-static {v3, v8}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    const-string v9, "trigger_content_update_delay"

    .line 60
    .line 61
    invoke-static {v3, v9}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    const-string v10, "trigger_max_content_delay"

    .line 66
    .line 67
    invoke-static {v3, v10}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v10

    .line 71
    const-string v11, "content_uri_triggers"

    .line 72
    .line 73
    invoke-static {v3, v11}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    const-string v12, "id"

    .line 78
    .line 79
    invoke-static {v3, v12}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v12

    .line 83
    const-string v13, "state"

    .line 84
    .line 85
    invoke-static {v3, v13}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v13

    .line 89
    const-string v14, "worker_class_name"

    .line 90
    .line 91
    invoke-static {v3, v14}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    move-result v14

    .line 95
    const-string v15, "input_merger_class_name"

    .line 96
    .line 97
    invoke-static {v3, v15}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v15

    .line 101
    const-string v2, "input"

    .line 102
    .line 103
    invoke-static {v3, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    const-string v4, "output"

    .line 108
    .line 109
    invoke-static {v3, v4}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 113
    move-object/from16 v16, v1

    .line 114
    .line 115
    :try_start_1
    const-string v1, "initial_delay"

    .line 116
    .line 117
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    move/from16 p1, v1

    .line 122
    .line 123
    const-string v1, "interval_duration"

    .line 124
    .line 125
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    move/from16 v17, v1

    .line 130
    .line 131
    const-string v1, "flex_duration"

    .line 132
    .line 133
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    move/from16 v18, v1

    .line 138
    .line 139
    const-string v1, "run_attempt_count"

    .line 140
    .line 141
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    move/from16 v19, v1

    .line 146
    .line 147
    const-string v1, "backoff_policy"

    .line 148
    .line 149
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    move/from16 v20, v1

    .line 154
    .line 155
    const-string v1, "backoff_delay_duration"

    .line 156
    .line 157
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    move/from16 v21, v1

    .line 162
    .line 163
    const-string v1, "period_start_time"

    .line 164
    .line 165
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    move/from16 v22, v1

    .line 170
    .line 171
    const-string v1, "minimum_retention_duration"

    .line 172
    .line 173
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    move/from16 v23, v1

    .line 178
    .line 179
    const-string v1, "schedule_requested_at"

    .line 180
    .line 181
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    move/from16 v24, v1

    .line 186
    .line 187
    const-string v1, "run_in_foreground"

    .line 188
    .line 189
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    move/from16 v25, v1

    .line 194
    .line 195
    const-string v1, "out_of_quota_policy"

    .line 196
    .line 197
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    move/from16 v26, v1

    .line 202
    .line 203
    new-instance v1, Ljava/util/ArrayList;

    .line 204
    .line 205
    move/from16 v27, v4

    .line 206
    .line 207
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 212
    .line 213
    .line 214
    :goto_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    if-eqz v4, :cond_5

    .line 219
    .line 220
    invoke-interface {v3, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    move/from16 v28, v12

    .line 225
    .line 226
    invoke-interface {v3, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v12

    .line 230
    move/from16 v29, v14

    .line 231
    .line 232
    new-instance v14, Landroidx/work/c;

    .line 233
    .line 234
    invoke-direct {v14}, Landroidx/work/c;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 238
    .line 239
    .line 240
    move-result v30

    .line 241
    move/from16 v31, v0

    .line 242
    .line 243
    invoke-static/range {v30 .. v30}, LN0/v;->e(I)Landroidx/work/n;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {v14, v0}, Landroidx/work/c;->k(Landroidx/work/n;)V

    .line 248
    .line 249
    .line 250
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_0

    .line 255
    .line 256
    const/4 v0, 0x1

    .line 257
    goto :goto_1

    .line 258
    :cond_0
    const/4 v0, 0x0

    .line 259
    :goto_1
    invoke-virtual {v14, v0}, Landroidx/work/c;->m(Z)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    if-eqz v0, :cond_1

    .line 267
    .line 268
    const/4 v0, 0x1

    .line 269
    goto :goto_2

    .line 270
    :cond_1
    const/4 v0, 0x0

    .line 271
    :goto_2
    invoke-virtual {v14, v0}, Landroidx/work/c;->n(Z)V

    .line 272
    .line 273
    .line 274
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_2

    .line 279
    .line 280
    const/4 v0, 0x1

    .line 281
    goto :goto_3

    .line 282
    :cond_2
    const/4 v0, 0x0

    .line 283
    :goto_3
    invoke-virtual {v14, v0}, Landroidx/work/c;->l(Z)V

    .line 284
    .line 285
    .line 286
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_3

    .line 291
    .line 292
    const/4 v0, 0x1

    .line 293
    goto :goto_4

    .line 294
    :cond_3
    const/4 v0, 0x0

    .line 295
    :goto_4
    invoke-virtual {v14, v0}, Landroidx/work/c;->o(Z)V

    .line 296
    .line 297
    .line 298
    move v0, v5

    .line 299
    move/from16 v30, v6

    .line 300
    .line 301
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 302
    .line 303
    .line 304
    move-result-wide v5

    .line 305
    invoke-virtual {v14, v5, v6}, Landroidx/work/c;->p(J)V

    .line 306
    .line 307
    .line 308
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 309
    .line 310
    .line 311
    move-result-wide v5

    .line 312
    invoke-virtual {v14, v5, v6}, Landroidx/work/c;->q(J)V

    .line 313
    .line 314
    .line 315
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getBlob(I)[B

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    invoke-static {v5}, LN0/v;->b([B)Landroidx/work/d;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    invoke-virtual {v14, v5}, Landroidx/work/c;->j(Landroidx/work/d;)V

    .line 324
    .line 325
    .line 326
    new-instance v5, LN0/p;

    .line 327
    .line 328
    invoke-direct {v5, v4, v12}, LN0/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-interface {v3, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 332
    .line 333
    .line 334
    move-result v4

    .line 335
    invoke-static {v4}, LN0/v;->g(I)Landroidx/work/w;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    iput-object v4, v5, LN0/p;->b:Landroidx/work/w;

    .line 340
    .line 341
    invoke-interface {v3, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    iput-object v4, v5, LN0/p;->d:Ljava/lang/String;

    .line 346
    .line 347
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    invoke-static {v4}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    iput-object v4, v5, LN0/p;->e:Landroidx/work/e;

    .line 356
    .line 357
    move/from16 v4, v27

    .line 358
    .line 359
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getBlob(I)[B

    .line 360
    .line 361
    .line 362
    move-result-object v6

    .line 363
    invoke-static {v6}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 364
    .line 365
    .line 366
    move-result-object v6

    .line 367
    iput-object v6, v5, LN0/p;->f:Landroidx/work/e;

    .line 368
    .line 369
    move/from16 v6, p1

    .line 370
    .line 371
    move/from16 p1, v7

    .line 372
    .line 373
    move v12, v8

    .line 374
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 375
    .line 376
    .line 377
    move-result-wide v7

    .line 378
    iput-wide v7, v5, LN0/p;->g:J

    .line 379
    .line 380
    move/from16 v7, v17

    .line 381
    .line 382
    move/from16 v17, v9

    .line 383
    .line 384
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 385
    .line 386
    .line 387
    move-result-wide v8

    .line 388
    iput-wide v8, v5, LN0/p;->h:J

    .line 389
    .line 390
    move v9, v6

    .line 391
    move/from16 v8, v18

    .line 392
    .line 393
    move/from16 v18, v7

    .line 394
    .line 395
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 396
    .line 397
    .line 398
    move-result-wide v6

    .line 399
    iput-wide v6, v5, LN0/p;->i:J

    .line 400
    .line 401
    move/from16 v6, v19

    .line 402
    .line 403
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 404
    .line 405
    .line 406
    move-result v7

    .line 407
    iput v7, v5, LN0/p;->k:I

    .line 408
    .line 409
    move/from16 v7, v20

    .line 410
    .line 411
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 412
    .line 413
    .line 414
    move-result v19

    .line 415
    move/from16 v20, v0

    .line 416
    .line 417
    invoke-static/range {v19 .. v19}, LN0/v;->d(I)Landroidx/work/a;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    iput-object v0, v5, LN0/p;->l:Landroidx/work/a;

    .line 422
    .line 423
    move/from16 v19, v6

    .line 424
    .line 425
    move/from16 v0, v21

    .line 426
    .line 427
    move/from16 v21, v7

    .line 428
    .line 429
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 430
    .line 431
    .line 432
    move-result-wide v6

    .line 433
    iput-wide v6, v5, LN0/p;->m:J

    .line 434
    .line 435
    move/from16 v6, v22

    .line 436
    .line 437
    move/from16 v22, v8

    .line 438
    .line 439
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 440
    .line 441
    .line 442
    move-result-wide v7

    .line 443
    iput-wide v7, v5, LN0/p;->n:J

    .line 444
    .line 445
    move/from16 v7, v23

    .line 446
    .line 447
    move/from16 v23, v9

    .line 448
    .line 449
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 450
    .line 451
    .line 452
    move-result-wide v8

    .line 453
    iput-wide v8, v5, LN0/p;->o:J

    .line 454
    .line 455
    move v9, v6

    .line 456
    move/from16 v8, v24

    .line 457
    .line 458
    move/from16 v24, v7

    .line 459
    .line 460
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 461
    .line 462
    .line 463
    move-result-wide v6

    .line 464
    iput-wide v6, v5, LN0/p;->p:J

    .line 465
    .line 466
    move/from16 v6, v25

    .line 467
    .line 468
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 469
    .line 470
    .line 471
    move-result v7

    .line 472
    if-eqz v7, :cond_4

    .line 473
    .line 474
    const/4 v7, 0x1

    .line 475
    goto :goto_5

    .line 476
    :cond_4
    const/4 v7, 0x0

    .line 477
    :goto_5
    iput-boolean v7, v5, LN0/p;->q:Z

    .line 478
    .line 479
    move/from16 v7, v26

    .line 480
    .line 481
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 482
    .line 483
    .line 484
    move-result v25

    .line 485
    move/from16 v26, v0

    .line 486
    .line 487
    invoke-static/range {v25 .. v25}, LN0/v;->f(I)Landroidx/work/q;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    iput-object v0, v5, LN0/p;->r:Landroidx/work/q;

    .line 492
    .line 493
    iput-object v14, v5, LN0/p;->j:Landroidx/work/c;

    .line 494
    .line 495
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 496
    .line 497
    .line 498
    move/from16 v0, v22

    .line 499
    .line 500
    move/from16 v22, v9

    .line 501
    .line 502
    move/from16 v9, v17

    .line 503
    .line 504
    move/from16 v17, v18

    .line 505
    .line 506
    move/from16 v18, v0

    .line 507
    .line 508
    move/from16 v27, v4

    .line 509
    .line 510
    move/from16 v25, v6

    .line 511
    .line 512
    move/from16 v5, v20

    .line 513
    .line 514
    move/from16 v20, v21

    .line 515
    .line 516
    move/from16 v21, v26

    .line 517
    .line 518
    move/from16 v14, v29

    .line 519
    .line 520
    move/from16 v6, v30

    .line 521
    .line 522
    move/from16 v0, v31

    .line 523
    .line 524
    move/from16 v26, v7

    .line 525
    .line 526
    move/from16 v7, p1

    .line 527
    .line 528
    move/from16 p1, v23

    .line 529
    .line 530
    move/from16 v23, v24

    .line 531
    .line 532
    move/from16 v24, v8

    .line 533
    .line 534
    move v8, v12

    .line 535
    move/from16 v12, v28

    .line 536
    .line 537
    goto/16 :goto_0

    .line 538
    .line 539
    :catchall_0
    move-exception v0

    .line 540
    goto :goto_6

    .line 541
    :cond_5
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 542
    .line 543
    .line 544
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 545
    .line 546
    .line 547
    return-object v1

    .line 548
    :catchall_1
    move-exception v0

    .line 549
    move-object/from16 v16, v1

    .line 550
    .line 551
    :goto_6
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 552
    .line 553
    .line 554
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 555
    .line 556
    .line 557
    throw v0
.end method

.method public g()Ljava/util/List;
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v1, v2}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v3, v0, LN0/r;->a:Lq0/q;

    .line 11
    .line 12
    invoke-virtual {v3}, Lq0/q;->d()V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, LN0/r;->a:Lq0/q;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static {v0, v1, v2, v3}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    :try_start_0
    const-string v0, "required_network_type"

    .line 23
    .line 24
    invoke-static {v3, v0}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const-string v4, "requires_charging"

    .line 29
    .line 30
    invoke-static {v3, v4}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    const-string v5, "requires_device_idle"

    .line 35
    .line 36
    invoke-static {v3, v5}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    const-string v6, "requires_battery_not_low"

    .line 41
    .line 42
    invoke-static {v3, v6}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    const-string v7, "requires_storage_not_low"

    .line 47
    .line 48
    invoke-static {v3, v7}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    const-string v8, "trigger_content_update_delay"

    .line 53
    .line 54
    invoke-static {v3, v8}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    const-string v9, "trigger_max_content_delay"

    .line 59
    .line 60
    invoke-static {v3, v9}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v9

    .line 64
    const-string v10, "content_uri_triggers"

    .line 65
    .line 66
    invoke-static {v3, v10}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    const-string v11, "id"

    .line 71
    .line 72
    invoke-static {v3, v11}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    const-string v12, "state"

    .line 77
    .line 78
    invoke-static {v3, v12}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    const-string v13, "worker_class_name"

    .line 83
    .line 84
    invoke-static {v3, v13}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v13

    .line 88
    const-string v14, "input_merger_class_name"

    .line 89
    .line 90
    invoke-static {v3, v14}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v14

    .line 94
    const-string v15, "input"

    .line 95
    .line 96
    invoke-static {v3, v15}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v15

    .line 100
    const-string v2, "output"

    .line 101
    .line 102
    invoke-static {v3, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 106
    move-object/from16 v16, v1

    .line 107
    .line 108
    :try_start_1
    const-string v1, "initial_delay"

    .line 109
    .line 110
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    move/from16 p0, v1

    .line 115
    .line 116
    const-string v1, "interval_duration"

    .line 117
    .line 118
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    move/from16 v17, v1

    .line 123
    .line 124
    const-string v1, "flex_duration"

    .line 125
    .line 126
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    move/from16 v18, v1

    .line 131
    .line 132
    const-string v1, "run_attempt_count"

    .line 133
    .line 134
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    move/from16 v19, v1

    .line 139
    .line 140
    const-string v1, "backoff_policy"

    .line 141
    .line 142
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    move/from16 v20, v1

    .line 147
    .line 148
    const-string v1, "backoff_delay_duration"

    .line 149
    .line 150
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    move/from16 v21, v1

    .line 155
    .line 156
    const-string v1, "period_start_time"

    .line 157
    .line 158
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    move/from16 v22, v1

    .line 163
    .line 164
    const-string v1, "minimum_retention_duration"

    .line 165
    .line 166
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    move/from16 v23, v1

    .line 171
    .line 172
    const-string v1, "schedule_requested_at"

    .line 173
    .line 174
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    move/from16 v24, v1

    .line 179
    .line 180
    const-string v1, "run_in_foreground"

    .line 181
    .line 182
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    move/from16 v25, v1

    .line 187
    .line 188
    const-string v1, "out_of_quota_policy"

    .line 189
    .line 190
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    move/from16 v26, v1

    .line 195
    .line 196
    new-instance v1, Ljava/util/ArrayList;

    .line 197
    .line 198
    move/from16 v27, v2

    .line 199
    .line 200
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 205
    .line 206
    .line 207
    :goto_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    if-eqz v2, :cond_5

    .line 212
    .line 213
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    move/from16 v28, v11

    .line 218
    .line 219
    invoke-interface {v3, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v11

    .line 223
    move/from16 v29, v13

    .line 224
    .line 225
    new-instance v13, Landroidx/work/c;

    .line 226
    .line 227
    invoke-direct {v13}, Landroidx/work/c;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 231
    .line 232
    .line 233
    move-result v30

    .line 234
    move/from16 v31, v0

    .line 235
    .line 236
    invoke-static/range {v30 .. v30}, LN0/v;->e(I)Landroidx/work/n;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-virtual {v13, v0}, Landroidx/work/c;->k(Landroidx/work/n;)V

    .line 241
    .line 242
    .line 243
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    const/16 v30, 0x1

    .line 248
    .line 249
    if-eqz v0, :cond_0

    .line 250
    .line 251
    move/from16 v0, v30

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :cond_0
    const/4 v0, 0x0

    .line 255
    :goto_1
    invoke-virtual {v13, v0}, Landroidx/work/c;->m(Z)V

    .line 256
    .line 257
    .line 258
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_1

    .line 263
    .line 264
    move/from16 v0, v30

    .line 265
    .line 266
    goto :goto_2

    .line 267
    :cond_1
    const/4 v0, 0x0

    .line 268
    :goto_2
    invoke-virtual {v13, v0}, Landroidx/work/c;->n(Z)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_2

    .line 276
    .line 277
    move/from16 v0, v30

    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_2
    const/4 v0, 0x0

    .line 281
    :goto_3
    invoke-virtual {v13, v0}, Landroidx/work/c;->l(Z)V

    .line 282
    .line 283
    .line 284
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_3

    .line 289
    .line 290
    move/from16 v0, v30

    .line 291
    .line 292
    goto :goto_4

    .line 293
    :cond_3
    const/4 v0, 0x0

    .line 294
    :goto_4
    invoke-virtual {v13, v0}, Landroidx/work/c;->o(Z)V

    .line 295
    .line 296
    .line 297
    move v0, v4

    .line 298
    move/from16 v32, v5

    .line 299
    .line 300
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 301
    .line 302
    .line 303
    move-result-wide v4

    .line 304
    invoke-virtual {v13, v4, v5}, Landroidx/work/c;->p(J)V

    .line 305
    .line 306
    .line 307
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 308
    .line 309
    .line 310
    move-result-wide v4

    .line 311
    invoke-virtual {v13, v4, v5}, Landroidx/work/c;->q(J)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    invoke-static {v4}, LN0/v;->b([B)Landroidx/work/d;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    invoke-virtual {v13, v4}, Landroidx/work/c;->j(Landroidx/work/d;)V

    .line 323
    .line 324
    .line 325
    new-instance v4, LN0/p;

    .line 326
    .line 327
    invoke-direct {v4, v2, v11}, LN0/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-interface {v3, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    invoke-static {v2}, LN0/v;->g(I)Landroidx/work/w;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    iput-object v2, v4, LN0/p;->b:Landroidx/work/w;

    .line 339
    .line 340
    invoke-interface {v3, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    iput-object v2, v4, LN0/p;->d:Ljava/lang/String;

    .line 345
    .line 346
    invoke-interface {v3, v15}, Landroid/database/Cursor;->getBlob(I)[B

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    invoke-static {v2}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    iput-object v2, v4, LN0/p;->e:Landroidx/work/e;

    .line 355
    .line 356
    move/from16 v2, v27

    .line 357
    .line 358
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    invoke-static {v5}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 363
    .line 364
    .line 365
    move-result-object v5

    .line 366
    iput-object v5, v4, LN0/p;->f:Landroidx/work/e;

    .line 367
    .line 368
    move/from16 v5, p0

    .line 369
    .line 370
    move/from16 p0, v6

    .line 371
    .line 372
    move v11, v7

    .line 373
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 374
    .line 375
    .line 376
    move-result-wide v6

    .line 377
    iput-wide v6, v4, LN0/p;->g:J

    .line 378
    .line 379
    move/from16 v6, v17

    .line 380
    .line 381
    move/from16 v17, v8

    .line 382
    .line 383
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 384
    .line 385
    .line 386
    move-result-wide v7

    .line 387
    iput-wide v7, v4, LN0/p;->h:J

    .line 388
    .line 389
    move v8, v5

    .line 390
    move/from16 v7, v18

    .line 391
    .line 392
    move/from16 v18, v6

    .line 393
    .line 394
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 395
    .line 396
    .line 397
    move-result-wide v5

    .line 398
    iput-wide v5, v4, LN0/p;->i:J

    .line 399
    .line 400
    move/from16 v5, v19

    .line 401
    .line 402
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 403
    .line 404
    .line 405
    move-result v6

    .line 406
    iput v6, v4, LN0/p;->k:I

    .line 407
    .line 408
    move/from16 v6, v20

    .line 409
    .line 410
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 411
    .line 412
    .line 413
    move-result v19

    .line 414
    move/from16 v20, v0

    .line 415
    .line 416
    invoke-static/range {v19 .. v19}, LN0/v;->d(I)Landroidx/work/a;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    iput-object v0, v4, LN0/p;->l:Landroidx/work/a;

    .line 421
    .line 422
    move/from16 v19, v5

    .line 423
    .line 424
    move/from16 v0, v21

    .line 425
    .line 426
    move/from16 v21, v6

    .line 427
    .line 428
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 429
    .line 430
    .line 431
    move-result-wide v5

    .line 432
    iput-wide v5, v4, LN0/p;->m:J

    .line 433
    .line 434
    move/from16 v5, v22

    .line 435
    .line 436
    move/from16 v22, v7

    .line 437
    .line 438
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 439
    .line 440
    .line 441
    move-result-wide v6

    .line 442
    iput-wide v6, v4, LN0/p;->n:J

    .line 443
    .line 444
    move/from16 v6, v23

    .line 445
    .line 446
    move/from16 v23, v8

    .line 447
    .line 448
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 449
    .line 450
    .line 451
    move-result-wide v7

    .line 452
    iput-wide v7, v4, LN0/p;->o:J

    .line 453
    .line 454
    move v8, v5

    .line 455
    move/from16 v7, v24

    .line 456
    .line 457
    move/from16 v24, v6

    .line 458
    .line 459
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 460
    .line 461
    .line 462
    move-result-wide v5

    .line 463
    iput-wide v5, v4, LN0/p;->p:J

    .line 464
    .line 465
    move/from16 v5, v25

    .line 466
    .line 467
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 468
    .line 469
    .line 470
    move-result v6

    .line 471
    if-eqz v6, :cond_4

    .line 472
    .line 473
    move/from16 v6, v30

    .line 474
    .line 475
    goto :goto_5

    .line 476
    :cond_4
    const/4 v6, 0x0

    .line 477
    :goto_5
    iput-boolean v6, v4, LN0/p;->q:Z

    .line 478
    .line 479
    move/from16 v6, v26

    .line 480
    .line 481
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 482
    .line 483
    .line 484
    move-result v25

    .line 485
    move/from16 v26, v0

    .line 486
    .line 487
    invoke-static/range {v25 .. v25}, LN0/v;->f(I)Landroidx/work/q;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    iput-object v0, v4, LN0/p;->r:Landroidx/work/q;

    .line 492
    .line 493
    iput-object v13, v4, LN0/p;->j:Landroidx/work/c;

    .line 494
    .line 495
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 496
    .line 497
    .line 498
    move/from16 v0, v22

    .line 499
    .line 500
    move/from16 v22, v8

    .line 501
    .line 502
    move/from16 v8, v17

    .line 503
    .line 504
    move/from16 v17, v18

    .line 505
    .line 506
    move/from16 v18, v0

    .line 507
    .line 508
    move/from16 v27, v2

    .line 509
    .line 510
    move/from16 v25, v5

    .line 511
    .line 512
    move/from16 v4, v20

    .line 513
    .line 514
    move/from16 v20, v21

    .line 515
    .line 516
    move/from16 v21, v26

    .line 517
    .line 518
    move/from16 v13, v29

    .line 519
    .line 520
    move/from16 v0, v31

    .line 521
    .line 522
    move/from16 v5, v32

    .line 523
    .line 524
    move/from16 v26, v6

    .line 525
    .line 526
    move/from16 v6, p0

    .line 527
    .line 528
    move/from16 p0, v23

    .line 529
    .line 530
    move/from16 v23, v24

    .line 531
    .line 532
    move/from16 v24, v7

    .line 533
    .line 534
    move v7, v11

    .line 535
    move/from16 v11, v28

    .line 536
    .line 537
    goto/16 :goto_0

    .line 538
    .line 539
    :catchall_0
    move-exception v0

    .line 540
    goto :goto_6

    .line 541
    :cond_5
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 542
    .line 543
    .line 544
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 545
    .line 546
    .line 547
    return-object v1

    .line 548
    :catchall_1
    move-exception v0

    .line 549
    move-object/from16 v16, v1

    .line 550
    .line 551
    :goto_6
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 552
    .line 553
    .line 554
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 555
    .line 556
    .line 557
    throw v0
.end method

.method public h(Ljava/lang/String;Landroidx/work/e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/r;->d:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p2}, Landroidx/work/e;->l(Landroidx/work/e;)[B

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const/4 v1, 0x1

    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    invoke-interface {v0, v1}, Lu0/i;->c1(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v0, v1, p2}, Lu0/i;->w0(I[B)V

    .line 24
    .line 25
    .line 26
    :goto_0
    const/4 p2, 0x2

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    invoke-interface {v0, p2}, Lu0/i;->c1(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-interface {v0, p2, p1}, Lu0/i;->M(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :goto_1
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 37
    .line 38
    invoke-virtual {p1}, Lq0/q;->e()V

    .line 39
    .line 40
    .line 41
    :try_start_0
    invoke-interface {v0}, Lu0/k;->R()I

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 45
    .line 46
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 50
    .line 51
    invoke-virtual {p1}, Lq0/q;->i()V

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, LN0/r;->d:Lq0/x;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    iget-object p2, p0, LN0/r;->a:Lq0/q;

    .line 62
    .line 63
    invoke-virtual {p2}, Lq0/q;->i()V

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, LN0/r;->d:Lq0/x;

    .line 67
    .line 68
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 69
    .line 70
    .line 71
    throw p1
.end method

.method public i()Ljava/util/List;
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v1, v2}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v3, v0, LN0/r;->a:Lq0/q;

    .line 11
    .line 12
    invoke-virtual {v3}, Lq0/q;->d()V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, LN0/r;->a:Lq0/q;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static {v0, v1, v2, v3}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    :try_start_0
    const-string v0, "required_network_type"

    .line 23
    .line 24
    invoke-static {v3, v0}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const-string v4, "requires_charging"

    .line 29
    .line 30
    invoke-static {v3, v4}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    const-string v5, "requires_device_idle"

    .line 35
    .line 36
    invoke-static {v3, v5}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    const-string v6, "requires_battery_not_low"

    .line 41
    .line 42
    invoke-static {v3, v6}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    const-string v7, "requires_storage_not_low"

    .line 47
    .line 48
    invoke-static {v3, v7}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    const-string v8, "trigger_content_update_delay"

    .line 53
    .line 54
    invoke-static {v3, v8}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    const-string v9, "trigger_max_content_delay"

    .line 59
    .line 60
    invoke-static {v3, v9}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v9

    .line 64
    const-string v10, "content_uri_triggers"

    .line 65
    .line 66
    invoke-static {v3, v10}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    const-string v11, "id"

    .line 71
    .line 72
    invoke-static {v3, v11}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    const-string v12, "state"

    .line 77
    .line 78
    invoke-static {v3, v12}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    const-string v13, "worker_class_name"

    .line 83
    .line 84
    invoke-static {v3, v13}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v13

    .line 88
    const-string v14, "input_merger_class_name"

    .line 89
    .line 90
    invoke-static {v3, v14}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v14

    .line 94
    const-string v15, "input"

    .line 95
    .line 96
    invoke-static {v3, v15}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v15

    .line 100
    const-string v2, "output"

    .line 101
    .line 102
    invoke-static {v3, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 106
    move-object/from16 v16, v1

    .line 107
    .line 108
    :try_start_1
    const-string v1, "initial_delay"

    .line 109
    .line 110
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    move/from16 p0, v1

    .line 115
    .line 116
    const-string v1, "interval_duration"

    .line 117
    .line 118
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    move/from16 v17, v1

    .line 123
    .line 124
    const-string v1, "flex_duration"

    .line 125
    .line 126
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    move/from16 v18, v1

    .line 131
    .line 132
    const-string v1, "run_attempt_count"

    .line 133
    .line 134
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    move/from16 v19, v1

    .line 139
    .line 140
    const-string v1, "backoff_policy"

    .line 141
    .line 142
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    move/from16 v20, v1

    .line 147
    .line 148
    const-string v1, "backoff_delay_duration"

    .line 149
    .line 150
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    move/from16 v21, v1

    .line 155
    .line 156
    const-string v1, "period_start_time"

    .line 157
    .line 158
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    move/from16 v22, v1

    .line 163
    .line 164
    const-string v1, "minimum_retention_duration"

    .line 165
    .line 166
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    move/from16 v23, v1

    .line 171
    .line 172
    const-string v1, "schedule_requested_at"

    .line 173
    .line 174
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    move/from16 v24, v1

    .line 179
    .line 180
    const-string v1, "run_in_foreground"

    .line 181
    .line 182
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    move/from16 v25, v1

    .line 187
    .line 188
    const-string v1, "out_of_quota_policy"

    .line 189
    .line 190
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    move/from16 v26, v1

    .line 195
    .line 196
    new-instance v1, Ljava/util/ArrayList;

    .line 197
    .line 198
    move/from16 v27, v2

    .line 199
    .line 200
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 205
    .line 206
    .line 207
    :goto_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    if-eqz v2, :cond_5

    .line 212
    .line 213
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    move/from16 v28, v11

    .line 218
    .line 219
    invoke-interface {v3, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v11

    .line 223
    move/from16 v29, v13

    .line 224
    .line 225
    new-instance v13, Landroidx/work/c;

    .line 226
    .line 227
    invoke-direct {v13}, Landroidx/work/c;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 231
    .line 232
    .line 233
    move-result v30

    .line 234
    move/from16 v31, v0

    .line 235
    .line 236
    invoke-static/range {v30 .. v30}, LN0/v;->e(I)Landroidx/work/n;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-virtual {v13, v0}, Landroidx/work/c;->k(Landroidx/work/n;)V

    .line 241
    .line 242
    .line 243
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    const/16 v30, 0x1

    .line 248
    .line 249
    if-eqz v0, :cond_0

    .line 250
    .line 251
    move/from16 v0, v30

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :cond_0
    const/4 v0, 0x0

    .line 255
    :goto_1
    invoke-virtual {v13, v0}, Landroidx/work/c;->m(Z)V

    .line 256
    .line 257
    .line 258
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_1

    .line 263
    .line 264
    move/from16 v0, v30

    .line 265
    .line 266
    goto :goto_2

    .line 267
    :cond_1
    const/4 v0, 0x0

    .line 268
    :goto_2
    invoke-virtual {v13, v0}, Landroidx/work/c;->n(Z)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_2

    .line 276
    .line 277
    move/from16 v0, v30

    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_2
    const/4 v0, 0x0

    .line 281
    :goto_3
    invoke-virtual {v13, v0}, Landroidx/work/c;->l(Z)V

    .line 282
    .line 283
    .line 284
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_3

    .line 289
    .line 290
    move/from16 v0, v30

    .line 291
    .line 292
    goto :goto_4

    .line 293
    :cond_3
    const/4 v0, 0x0

    .line 294
    :goto_4
    invoke-virtual {v13, v0}, Landroidx/work/c;->o(Z)V

    .line 295
    .line 296
    .line 297
    move v0, v4

    .line 298
    move/from16 v32, v5

    .line 299
    .line 300
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 301
    .line 302
    .line 303
    move-result-wide v4

    .line 304
    invoke-virtual {v13, v4, v5}, Landroidx/work/c;->p(J)V

    .line 305
    .line 306
    .line 307
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 308
    .line 309
    .line 310
    move-result-wide v4

    .line 311
    invoke-virtual {v13, v4, v5}, Landroidx/work/c;->q(J)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    invoke-static {v4}, LN0/v;->b([B)Landroidx/work/d;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    invoke-virtual {v13, v4}, Landroidx/work/c;->j(Landroidx/work/d;)V

    .line 323
    .line 324
    .line 325
    new-instance v4, LN0/p;

    .line 326
    .line 327
    invoke-direct {v4, v2, v11}, LN0/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-interface {v3, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    invoke-static {v2}, LN0/v;->g(I)Landroidx/work/w;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    iput-object v2, v4, LN0/p;->b:Landroidx/work/w;

    .line 339
    .line 340
    invoke-interface {v3, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    iput-object v2, v4, LN0/p;->d:Ljava/lang/String;

    .line 345
    .line 346
    invoke-interface {v3, v15}, Landroid/database/Cursor;->getBlob(I)[B

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    invoke-static {v2}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    iput-object v2, v4, LN0/p;->e:Landroidx/work/e;

    .line 355
    .line 356
    move/from16 v2, v27

    .line 357
    .line 358
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    invoke-static {v5}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 363
    .line 364
    .line 365
    move-result-object v5

    .line 366
    iput-object v5, v4, LN0/p;->f:Landroidx/work/e;

    .line 367
    .line 368
    move/from16 v5, p0

    .line 369
    .line 370
    move/from16 p0, v6

    .line 371
    .line 372
    move v11, v7

    .line 373
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 374
    .line 375
    .line 376
    move-result-wide v6

    .line 377
    iput-wide v6, v4, LN0/p;->g:J

    .line 378
    .line 379
    move/from16 v6, v17

    .line 380
    .line 381
    move/from16 v17, v8

    .line 382
    .line 383
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 384
    .line 385
    .line 386
    move-result-wide v7

    .line 387
    iput-wide v7, v4, LN0/p;->h:J

    .line 388
    .line 389
    move v8, v5

    .line 390
    move/from16 v7, v18

    .line 391
    .line 392
    move/from16 v18, v6

    .line 393
    .line 394
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 395
    .line 396
    .line 397
    move-result-wide v5

    .line 398
    iput-wide v5, v4, LN0/p;->i:J

    .line 399
    .line 400
    move/from16 v5, v19

    .line 401
    .line 402
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 403
    .line 404
    .line 405
    move-result v6

    .line 406
    iput v6, v4, LN0/p;->k:I

    .line 407
    .line 408
    move/from16 v6, v20

    .line 409
    .line 410
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 411
    .line 412
    .line 413
    move-result v19

    .line 414
    move/from16 v20, v0

    .line 415
    .line 416
    invoke-static/range {v19 .. v19}, LN0/v;->d(I)Landroidx/work/a;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    iput-object v0, v4, LN0/p;->l:Landroidx/work/a;

    .line 421
    .line 422
    move/from16 v19, v5

    .line 423
    .line 424
    move/from16 v0, v21

    .line 425
    .line 426
    move/from16 v21, v6

    .line 427
    .line 428
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 429
    .line 430
    .line 431
    move-result-wide v5

    .line 432
    iput-wide v5, v4, LN0/p;->m:J

    .line 433
    .line 434
    move/from16 v5, v22

    .line 435
    .line 436
    move/from16 v22, v7

    .line 437
    .line 438
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 439
    .line 440
    .line 441
    move-result-wide v6

    .line 442
    iput-wide v6, v4, LN0/p;->n:J

    .line 443
    .line 444
    move/from16 v6, v23

    .line 445
    .line 446
    move/from16 v23, v8

    .line 447
    .line 448
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 449
    .line 450
    .line 451
    move-result-wide v7

    .line 452
    iput-wide v7, v4, LN0/p;->o:J

    .line 453
    .line 454
    move v8, v5

    .line 455
    move/from16 v7, v24

    .line 456
    .line 457
    move/from16 v24, v6

    .line 458
    .line 459
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 460
    .line 461
    .line 462
    move-result-wide v5

    .line 463
    iput-wide v5, v4, LN0/p;->p:J

    .line 464
    .line 465
    move/from16 v5, v25

    .line 466
    .line 467
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 468
    .line 469
    .line 470
    move-result v6

    .line 471
    if-eqz v6, :cond_4

    .line 472
    .line 473
    move/from16 v6, v30

    .line 474
    .line 475
    goto :goto_5

    .line 476
    :cond_4
    const/4 v6, 0x0

    .line 477
    :goto_5
    iput-boolean v6, v4, LN0/p;->q:Z

    .line 478
    .line 479
    move/from16 v6, v26

    .line 480
    .line 481
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 482
    .line 483
    .line 484
    move-result v25

    .line 485
    move/from16 v26, v0

    .line 486
    .line 487
    invoke-static/range {v25 .. v25}, LN0/v;->f(I)Landroidx/work/q;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    iput-object v0, v4, LN0/p;->r:Landroidx/work/q;

    .line 492
    .line 493
    iput-object v13, v4, LN0/p;->j:Landroidx/work/c;

    .line 494
    .line 495
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 496
    .line 497
    .line 498
    move/from16 v0, v22

    .line 499
    .line 500
    move/from16 v22, v8

    .line 501
    .line 502
    move/from16 v8, v17

    .line 503
    .line 504
    move/from16 v17, v18

    .line 505
    .line 506
    move/from16 v18, v0

    .line 507
    .line 508
    move/from16 v27, v2

    .line 509
    .line 510
    move/from16 v25, v5

    .line 511
    .line 512
    move/from16 v4, v20

    .line 513
    .line 514
    move/from16 v20, v21

    .line 515
    .line 516
    move/from16 v21, v26

    .line 517
    .line 518
    move/from16 v13, v29

    .line 519
    .line 520
    move/from16 v0, v31

    .line 521
    .line 522
    move/from16 v5, v32

    .line 523
    .line 524
    move/from16 v26, v6

    .line 525
    .line 526
    move/from16 v6, p0

    .line 527
    .line 528
    move/from16 p0, v23

    .line 529
    .line 530
    move/from16 v23, v24

    .line 531
    .line 532
    move/from16 v24, v7

    .line 533
    .line 534
    move v7, v11

    .line 535
    move/from16 v11, v28

    .line 536
    .line 537
    goto/16 :goto_0

    .line 538
    .line 539
    :catchall_0
    move-exception v0

    .line 540
    goto :goto_6

    .line 541
    :cond_5
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 542
    .line 543
    .line 544
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 545
    .line 546
    .line 547
    return-object v1

    .line 548
    :catchall_1
    move-exception v0

    .line 549
    move-object/from16 v16, v1

    .line 550
    .line 551
    :goto_6
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 552
    .line 553
    .line 554
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 555
    .line 556
    .line 557
    throw v0
.end method

.method public j()Z
    .locals 3

    .line 1
    const-string v0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v2, p0, LN0/r;->a:Lq0/q;

    .line 9
    .line 10
    invoke-virtual {v2}, Lq0/q;->d()V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LN0/r;->a:Lq0/q;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {p0, v0, v1, v2}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 27
    .line 28
    .line 29
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 40
    .line 41
    .line 42
    return v1

    .line 43
    :goto_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 47
    .line 48
    .line 49
    throw v1
.end method

.method public k(Ljava/lang/String;)Ljava/util/List;
    .locals 3

    .line 1
    const-string v0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lq0/u;->c1(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0, v1, p1}, Lq0/u;->M(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 18
    .line 19
    invoke-virtual {p1}, Lq0/q;->d()V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LN0/r;->a:Lq0/q;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {p0, v0, v1, p1}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :try_start_0
    new-instance p1, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    :goto_1
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    :goto_2
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public l(Ljava/lang/String;)Landroidx/work/w;
    .locals 3

    .line 1
    const-string v0, "SELECT state FROM workspec WHERE id=?"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lq0/u;->c1(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0, v1, p1}, Lq0/u;->M(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 18
    .line 19
    invoke-virtual {p1}, Lq0/q;->d()V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LN0/r;->a:Lq0/q;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {p0, v0, p1, v1}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getInt(I)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-static {p1}, LN0/v;->g(I)Landroidx/work/w;

    .line 41
    .line 42
    .line 43
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    goto :goto_1

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    :goto_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 51
    .line 52
    .line 53
    return-object v1

    .line 54
    :goto_2
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 58
    .line 59
    .line 60
    throw p1
.end method

.method public m(Ljava/lang/String;)LN0/p;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?"

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-static {v2, v3}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Lq0/u;->c1(I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v2, v3, v1}, Lq0/u;->M(ILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object v1, v0, LN0/r;->a:Lq0/q;

    .line 22
    .line 23
    invoke-virtual {v1}, Lq0/q;->d()V

    .line 24
    .line 25
    .line 26
    iget-object v0, v0, LN0/r;->a:Lq0/q;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-static {v0, v2, v1, v4}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    :try_start_0
    const-string v0, "required_network_type"

    .line 35
    .line 36
    invoke-static {v5, v0}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const-string v6, "requires_charging"

    .line 41
    .line 42
    invoke-static {v5, v6}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    const-string v7, "requires_device_idle"

    .line 47
    .line 48
    invoke-static {v5, v7}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    const-string v8, "requires_battery_not_low"

    .line 53
    .line 54
    invoke-static {v5, v8}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    const-string v9, "requires_storage_not_low"

    .line 59
    .line 60
    invoke-static {v5, v9}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v9

    .line 64
    const-string v10, "trigger_content_update_delay"

    .line 65
    .line 66
    invoke-static {v5, v10}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    const-string v11, "trigger_max_content_delay"

    .line 71
    .line 72
    invoke-static {v5, v11}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    const-string v12, "content_uri_triggers"

    .line 77
    .line 78
    invoke-static {v5, v12}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    const-string v13, "id"

    .line 83
    .line 84
    invoke-static {v5, v13}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v13

    .line 88
    const-string v14, "state"

    .line 89
    .line 90
    invoke-static {v5, v14}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v14

    .line 94
    const-string v15, "worker_class_name"

    .line 95
    .line 96
    invoke-static {v5, v15}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v15

    .line 100
    const-string v1, "input_merger_class_name"

    .line 101
    .line 102
    invoke-static {v5, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    const-string v3, "input"

    .line 107
    .line 108
    invoke-static {v5, v3}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    const-string v4, "output"

    .line 113
    .line 114
    invoke-static {v5, v4}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 118
    move-object/from16 v16, v2

    .line 119
    .line 120
    :try_start_1
    const-string v2, "initial_delay"

    .line 121
    .line 122
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    move/from16 v17, v2

    .line 127
    .line 128
    const-string v2, "interval_duration"

    .line 129
    .line 130
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    move/from16 v18, v2

    .line 135
    .line 136
    const-string v2, "flex_duration"

    .line 137
    .line 138
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    move/from16 v19, v2

    .line 143
    .line 144
    const-string v2, "run_attempt_count"

    .line 145
    .line 146
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    move/from16 v20, v2

    .line 151
    .line 152
    const-string v2, "backoff_policy"

    .line 153
    .line 154
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    move/from16 v21, v2

    .line 159
    .line 160
    const-string v2, "backoff_delay_duration"

    .line 161
    .line 162
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    move/from16 v22, v2

    .line 167
    .line 168
    const-string v2, "period_start_time"

    .line 169
    .line 170
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    move/from16 v23, v2

    .line 175
    .line 176
    const-string v2, "minimum_retention_duration"

    .line 177
    .line 178
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    move/from16 v24, v2

    .line 183
    .line 184
    const-string v2, "schedule_requested_at"

    .line 185
    .line 186
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    move/from16 v25, v2

    .line 191
    .line 192
    const-string v2, "run_in_foreground"

    .line 193
    .line 194
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    move/from16 v26, v2

    .line 199
    .line 200
    const-string v2, "out_of_quota_policy"

    .line 201
    .line 202
    invoke-static {v5, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    invoke-interface {v5}, Landroid/database/Cursor;->moveToFirst()Z

    .line 207
    .line 208
    .line 209
    move-result v27

    .line 210
    if-eqz v27, :cond_6

    .line 211
    .line 212
    invoke-interface {v5, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v13

    .line 216
    invoke-interface {v5, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v15

    .line 220
    move/from16 v27, v2

    .line 221
    .line 222
    new-instance v2, Landroidx/work/c;

    .line 223
    .line 224
    invoke-direct {v2}, Landroidx/work/c;-><init>()V

    .line 225
    .line 226
    .line 227
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    invoke-static {v0}, LN0/v;->e(I)Landroidx/work/n;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v2, v0}, Landroidx/work/c;->k(Landroidx/work/n;)V

    .line 236
    .line 237
    .line 238
    invoke-interface {v5, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_1

    .line 243
    .line 244
    const/4 v0, 0x1

    .line 245
    goto :goto_1

    .line 246
    :cond_1
    const/4 v0, 0x0

    .line 247
    :goto_1
    invoke-virtual {v2, v0}, Landroidx/work/c;->m(Z)V

    .line 248
    .line 249
    .line 250
    invoke-interface {v5, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_2

    .line 255
    .line 256
    const/4 v0, 0x1

    .line 257
    goto :goto_2

    .line 258
    :cond_2
    const/4 v0, 0x0

    .line 259
    :goto_2
    invoke-virtual {v2, v0}, Landroidx/work/c;->n(Z)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    if-eqz v0, :cond_3

    .line 267
    .line 268
    const/4 v0, 0x1

    .line 269
    goto :goto_3

    .line 270
    :cond_3
    const/4 v0, 0x0

    .line 271
    :goto_3
    invoke-virtual {v2, v0}, Landroidx/work/c;->l(Z)V

    .line 272
    .line 273
    .line 274
    invoke-interface {v5, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_4

    .line 279
    .line 280
    const/4 v0, 0x1

    .line 281
    goto :goto_4

    .line 282
    :cond_4
    const/4 v0, 0x0

    .line 283
    :goto_4
    invoke-virtual {v2, v0}, Landroidx/work/c;->o(Z)V

    .line 284
    .line 285
    .line 286
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 287
    .line 288
    .line 289
    move-result-wide v6

    .line 290
    invoke-virtual {v2, v6, v7}, Landroidx/work/c;->p(J)V

    .line 291
    .line 292
    .line 293
    invoke-interface {v5, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 294
    .line 295
    .line 296
    move-result-wide v6

    .line 297
    invoke-virtual {v2, v6, v7}, Landroidx/work/c;->q(J)V

    .line 298
    .line 299
    .line 300
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getBlob(I)[B

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-static {v0}, LN0/v;->b([B)Landroidx/work/d;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    invoke-virtual {v2, v0}, Landroidx/work/c;->j(Landroidx/work/d;)V

    .line 309
    .line 310
    .line 311
    new-instance v0, LN0/p;

    .line 312
    .line 313
    invoke-direct {v0, v13, v15}, LN0/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    invoke-interface {v5, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 317
    .line 318
    .line 319
    move-result v6

    .line 320
    invoke-static {v6}, LN0/v;->g(I)Landroidx/work/w;

    .line 321
    .line 322
    .line 323
    move-result-object v6

    .line 324
    iput-object v6, v0, LN0/p;->b:Landroidx/work/w;

    .line 325
    .line 326
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    iput-object v1, v0, LN0/p;->d:Ljava/lang/String;

    .line 331
    .line 332
    invoke-interface {v5, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-static {v1}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    iput-object v1, v0, LN0/p;->e:Landroidx/work/e;

    .line 341
    .line 342
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getBlob(I)[B

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-static {v1}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    iput-object v1, v0, LN0/p;->f:Landroidx/work/e;

    .line 351
    .line 352
    move/from16 v1, v17

    .line 353
    .line 354
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 355
    .line 356
    .line 357
    move-result-wide v3

    .line 358
    iput-wide v3, v0, LN0/p;->g:J

    .line 359
    .line 360
    move/from16 v1, v18

    .line 361
    .line 362
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 363
    .line 364
    .line 365
    move-result-wide v3

    .line 366
    iput-wide v3, v0, LN0/p;->h:J

    .line 367
    .line 368
    move/from16 v1, v19

    .line 369
    .line 370
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 371
    .line 372
    .line 373
    move-result-wide v3

    .line 374
    iput-wide v3, v0, LN0/p;->i:J

    .line 375
    .line 376
    move/from16 v1, v20

    .line 377
    .line 378
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 379
    .line 380
    .line 381
    move-result v1

    .line 382
    iput v1, v0, LN0/p;->k:I

    .line 383
    .line 384
    move/from16 v1, v21

    .line 385
    .line 386
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 387
    .line 388
    .line 389
    move-result v1

    .line 390
    invoke-static {v1}, LN0/v;->d(I)Landroidx/work/a;

    .line 391
    .line 392
    .line 393
    move-result-object v1

    .line 394
    iput-object v1, v0, LN0/p;->l:Landroidx/work/a;

    .line 395
    .line 396
    move/from16 v1, v22

    .line 397
    .line 398
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 399
    .line 400
    .line 401
    move-result-wide v3

    .line 402
    iput-wide v3, v0, LN0/p;->m:J

    .line 403
    .line 404
    move/from16 v1, v23

    .line 405
    .line 406
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 407
    .line 408
    .line 409
    move-result-wide v3

    .line 410
    iput-wide v3, v0, LN0/p;->n:J

    .line 411
    .line 412
    move/from16 v1, v24

    .line 413
    .line 414
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 415
    .line 416
    .line 417
    move-result-wide v3

    .line 418
    iput-wide v3, v0, LN0/p;->o:J

    .line 419
    .line 420
    move/from16 v1, v25

    .line 421
    .line 422
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 423
    .line 424
    .line 425
    move-result-wide v3

    .line 426
    iput-wide v3, v0, LN0/p;->p:J

    .line 427
    .line 428
    move/from16 v1, v26

    .line 429
    .line 430
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 431
    .line 432
    .line 433
    move-result v1

    .line 434
    if-eqz v1, :cond_5

    .line 435
    .line 436
    const/4 v3, 0x1

    .line 437
    goto :goto_5

    .line 438
    :cond_5
    const/4 v3, 0x0

    .line 439
    :goto_5
    iput-boolean v3, v0, LN0/p;->q:Z

    .line 440
    .line 441
    move/from16 v1, v27

    .line 442
    .line 443
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 444
    .line 445
    .line 446
    move-result v1

    .line 447
    invoke-static {v1}, LN0/v;->f(I)Landroidx/work/q;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    iput-object v1, v0, LN0/p;->r:Landroidx/work/q;

    .line 452
    .line 453
    iput-object v2, v0, LN0/p;->j:Landroidx/work/c;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 454
    .line 455
    move-object v4, v0

    .line 456
    goto :goto_6

    .line 457
    :catchall_0
    move-exception v0

    .line 458
    goto :goto_7

    .line 459
    :cond_6
    const/4 v4, 0x0

    .line 460
    :goto_6
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 461
    .line 462
    .line 463
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 464
    .line 465
    .line 466
    return-object v4

    .line 467
    :catchall_1
    move-exception v0

    .line 468
    move-object/from16 v16, v2

    .line 469
    .line 470
    :goto_7
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 471
    .line 472
    .line 473
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 474
    .line 475
    .line 476
    throw v0
.end method

.method public n(Ljava/lang/String;)I
    .locals 2

    .line 1
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/r;->g:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lu0/i;->c1(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-interface {v0, v1, p1}, Lu0/i;->M(ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 23
    .line 24
    invoke-virtual {p1}, Lq0/q;->e()V

    .line 25
    .line 26
    .line 27
    :try_start_0
    invoke-interface {v0}, Lu0/k;->R()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iget-object v1, p0, LN0/r;->a:Lq0/q;

    .line 32
    .line 33
    invoke-virtual {v1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, LN0/r;->a:Lq0/q;

    .line 37
    .line 38
    invoke-virtual {v1}, Lq0/q;->i()V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, LN0/r;->g:Lq0/x;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 44
    .line 45
    .line 46
    return p1

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    iget-object v1, p0, LN0/r;->a:Lq0/q;

    .line 49
    .line 50
    invoke-virtual {v1}, Lq0/q;->i()V

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, LN0/r;->g:Lq0/x;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 56
    .line 57
    .line 58
    throw p1
.end method

.method public o(Ljava/lang/String;)Ljava/util/List;
    .locals 3

    .line 1
    const-string v0, "SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lq0/u;->c1(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0, v1, p1}, Lq0/u;->M(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 18
    .line 19
    invoke-virtual {p1}, Lq0/q;->d()V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LN0/r;->a:Lq0/q;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {p0, v0, v1, p1}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :try_start_0
    new-instance p1, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    :goto_1
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v2}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 63
    .line 64
    .line 65
    return-object p1

    .line 66
    :goto_2
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Lq0/u;->release()V

    .line 70
    .line 71
    .line 72
    throw p1
.end method

.method public p(Ljava/lang/String;)I
    .locals 2

    .line 1
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/r;->f:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lu0/i;->c1(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-interface {v0, v1, p1}, Lu0/i;->M(ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 23
    .line 24
    invoke-virtual {p1}, Lq0/q;->e()V

    .line 25
    .line 26
    .line 27
    :try_start_0
    invoke-interface {v0}, Lu0/k;->R()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iget-object v1, p0, LN0/r;->a:Lq0/q;

    .line 32
    .line 33
    invoke-virtual {v1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, LN0/r;->a:Lq0/q;

    .line 37
    .line 38
    invoke-virtual {v1}, Lq0/q;->i()V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, LN0/r;->f:Lq0/x;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 44
    .line 45
    .line 46
    return p1

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    iget-object v1, p0, LN0/r;->a:Lq0/q;

    .line 49
    .line 50
    invoke-virtual {v1}, Lq0/q;->i()V

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, LN0/r;->f:Lq0/x;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 56
    .line 57
    .line 58
    throw p1
.end method

.method public q(Ljava/lang/String;J)V
    .locals 2

    .line 1
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/r;->e:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p2, p3}, Lu0/i;->q0(IJ)V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x2

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    invoke-interface {v0, p2}, Lu0/i;->c1(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v0, p2, p1}, Lu0/i;->M(ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 27
    .line 28
    invoke-virtual {p1}, Lq0/q;->e()V

    .line 29
    .line 30
    .line 31
    :try_start_0
    invoke-interface {v0}, Lu0/k;->R()I

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 35
    .line 36
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 40
    .line 41
    invoke-virtual {p1}, Lq0/q;->i()V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, LN0/r;->e:Lq0/x;

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    iget-object p2, p0, LN0/r;->a:Lq0/q;

    .line 52
    .line 53
    invoke-virtual {p2}, Lq0/q;->i()V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, LN0/r;->e:Lq0/x;

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 59
    .line 60
    .line 61
    throw p1
.end method

.method public r(I)Ljava/util/List;
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v1, v2}, Lq0/u;->h(Ljava/lang/String;I)Lq0/u;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    move/from16 v3, p1

    .line 11
    .line 12
    int-to-long v3, v3

    .line 13
    invoke-virtual {v1, v2, v3, v4}, Lq0/u;->q0(IJ)V

    .line 14
    .line 15
    .line 16
    iget-object v3, v0, LN0/r;->a:Lq0/q;

    .line 17
    .line 18
    invoke-virtual {v3}, Lq0/q;->d()V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, LN0/r;->a:Lq0/q;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-static {v0, v1, v4, v3}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    :try_start_0
    const-string v0, "required_network_type"

    .line 30
    .line 31
    invoke-static {v3, v0}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const-string v5, "requires_charging"

    .line 36
    .line 37
    invoke-static {v3, v5}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    const-string v6, "requires_device_idle"

    .line 42
    .line 43
    invoke-static {v3, v6}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    const-string v7, "requires_battery_not_low"

    .line 48
    .line 49
    invoke-static {v3, v7}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    const-string v8, "requires_storage_not_low"

    .line 54
    .line 55
    invoke-static {v3, v8}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    const-string v9, "trigger_content_update_delay"

    .line 60
    .line 61
    invoke-static {v3, v9}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    const-string v10, "trigger_max_content_delay"

    .line 66
    .line 67
    invoke-static {v3, v10}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v10

    .line 71
    const-string v11, "content_uri_triggers"

    .line 72
    .line 73
    invoke-static {v3, v11}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    const-string v12, "id"

    .line 78
    .line 79
    invoke-static {v3, v12}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v12

    .line 83
    const-string v13, "state"

    .line 84
    .line 85
    invoke-static {v3, v13}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v13

    .line 89
    const-string v14, "worker_class_name"

    .line 90
    .line 91
    invoke-static {v3, v14}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    move-result v14

    .line 95
    const-string v15, "input_merger_class_name"

    .line 96
    .line 97
    invoke-static {v3, v15}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v15

    .line 101
    const-string v2, "input"

    .line 102
    .line 103
    invoke-static {v3, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    const-string v4, "output"

    .line 108
    .line 109
    invoke-static {v3, v4}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 113
    move-object/from16 v16, v1

    .line 114
    .line 115
    :try_start_1
    const-string v1, "initial_delay"

    .line 116
    .line 117
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    move/from16 p1, v1

    .line 122
    .line 123
    const-string v1, "interval_duration"

    .line 124
    .line 125
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    move/from16 v17, v1

    .line 130
    .line 131
    const-string v1, "flex_duration"

    .line 132
    .line 133
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    move/from16 v18, v1

    .line 138
    .line 139
    const-string v1, "run_attempt_count"

    .line 140
    .line 141
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    move/from16 v19, v1

    .line 146
    .line 147
    const-string v1, "backoff_policy"

    .line 148
    .line 149
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    move/from16 v20, v1

    .line 154
    .line 155
    const-string v1, "backoff_delay_duration"

    .line 156
    .line 157
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    move/from16 v21, v1

    .line 162
    .line 163
    const-string v1, "period_start_time"

    .line 164
    .line 165
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    move/from16 v22, v1

    .line 170
    .line 171
    const-string v1, "minimum_retention_duration"

    .line 172
    .line 173
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    move/from16 v23, v1

    .line 178
    .line 179
    const-string v1, "schedule_requested_at"

    .line 180
    .line 181
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    move/from16 v24, v1

    .line 186
    .line 187
    const-string v1, "run_in_foreground"

    .line 188
    .line 189
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    move/from16 v25, v1

    .line 194
    .line 195
    const-string v1, "out_of_quota_policy"

    .line 196
    .line 197
    invoke-static {v3, v1}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    move/from16 v26, v1

    .line 202
    .line 203
    new-instance v1, Ljava/util/ArrayList;

    .line 204
    .line 205
    move/from16 v27, v4

    .line 206
    .line 207
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 212
    .line 213
    .line 214
    :goto_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    if-eqz v4, :cond_5

    .line 219
    .line 220
    invoke-interface {v3, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    move/from16 v28, v12

    .line 225
    .line 226
    invoke-interface {v3, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v12

    .line 230
    move/from16 v29, v14

    .line 231
    .line 232
    new-instance v14, Landroidx/work/c;

    .line 233
    .line 234
    invoke-direct {v14}, Landroidx/work/c;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 238
    .line 239
    .line 240
    move-result v30

    .line 241
    move/from16 v31, v0

    .line 242
    .line 243
    invoke-static/range {v30 .. v30}, LN0/v;->e(I)Landroidx/work/n;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {v14, v0}, Landroidx/work/c;->k(Landroidx/work/n;)V

    .line 248
    .line 249
    .line 250
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_0

    .line 255
    .line 256
    const/4 v0, 0x1

    .line 257
    goto :goto_1

    .line 258
    :cond_0
    const/4 v0, 0x0

    .line 259
    :goto_1
    invoke-virtual {v14, v0}, Landroidx/work/c;->m(Z)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    if-eqz v0, :cond_1

    .line 267
    .line 268
    const/4 v0, 0x1

    .line 269
    goto :goto_2

    .line 270
    :cond_1
    const/4 v0, 0x0

    .line 271
    :goto_2
    invoke-virtual {v14, v0}, Landroidx/work/c;->n(Z)V

    .line 272
    .line 273
    .line 274
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_2

    .line 279
    .line 280
    const/4 v0, 0x1

    .line 281
    goto :goto_3

    .line 282
    :cond_2
    const/4 v0, 0x0

    .line 283
    :goto_3
    invoke-virtual {v14, v0}, Landroidx/work/c;->l(Z)V

    .line 284
    .line 285
    .line 286
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_3

    .line 291
    .line 292
    const/4 v0, 0x1

    .line 293
    goto :goto_4

    .line 294
    :cond_3
    const/4 v0, 0x0

    .line 295
    :goto_4
    invoke-virtual {v14, v0}, Landroidx/work/c;->o(Z)V

    .line 296
    .line 297
    .line 298
    move v0, v5

    .line 299
    move/from16 v30, v6

    .line 300
    .line 301
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 302
    .line 303
    .line 304
    move-result-wide v5

    .line 305
    invoke-virtual {v14, v5, v6}, Landroidx/work/c;->p(J)V

    .line 306
    .line 307
    .line 308
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 309
    .line 310
    .line 311
    move-result-wide v5

    .line 312
    invoke-virtual {v14, v5, v6}, Landroidx/work/c;->q(J)V

    .line 313
    .line 314
    .line 315
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getBlob(I)[B

    .line 316
    .line 317
    .line 318
    move-result-object v5

    .line 319
    invoke-static {v5}, LN0/v;->b([B)Landroidx/work/d;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    invoke-virtual {v14, v5}, Landroidx/work/c;->j(Landroidx/work/d;)V

    .line 324
    .line 325
    .line 326
    new-instance v5, LN0/p;

    .line 327
    .line 328
    invoke-direct {v5, v4, v12}, LN0/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-interface {v3, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 332
    .line 333
    .line 334
    move-result v4

    .line 335
    invoke-static {v4}, LN0/v;->g(I)Landroidx/work/w;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    iput-object v4, v5, LN0/p;->b:Landroidx/work/w;

    .line 340
    .line 341
    invoke-interface {v3, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    iput-object v4, v5, LN0/p;->d:Ljava/lang/String;

    .line 346
    .line 347
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    invoke-static {v4}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    iput-object v4, v5, LN0/p;->e:Landroidx/work/e;

    .line 356
    .line 357
    move/from16 v4, v27

    .line 358
    .line 359
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getBlob(I)[B

    .line 360
    .line 361
    .line 362
    move-result-object v6

    .line 363
    invoke-static {v6}, Landroidx/work/e;->g([B)Landroidx/work/e;

    .line 364
    .line 365
    .line 366
    move-result-object v6

    .line 367
    iput-object v6, v5, LN0/p;->f:Landroidx/work/e;

    .line 368
    .line 369
    move/from16 v6, p1

    .line 370
    .line 371
    move/from16 p1, v7

    .line 372
    .line 373
    move v12, v8

    .line 374
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 375
    .line 376
    .line 377
    move-result-wide v7

    .line 378
    iput-wide v7, v5, LN0/p;->g:J

    .line 379
    .line 380
    move/from16 v7, v17

    .line 381
    .line 382
    move/from16 v17, v9

    .line 383
    .line 384
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 385
    .line 386
    .line 387
    move-result-wide v8

    .line 388
    iput-wide v8, v5, LN0/p;->h:J

    .line 389
    .line 390
    move v9, v6

    .line 391
    move/from16 v8, v18

    .line 392
    .line 393
    move/from16 v18, v7

    .line 394
    .line 395
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 396
    .line 397
    .line 398
    move-result-wide v6

    .line 399
    iput-wide v6, v5, LN0/p;->i:J

    .line 400
    .line 401
    move/from16 v6, v19

    .line 402
    .line 403
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 404
    .line 405
    .line 406
    move-result v7

    .line 407
    iput v7, v5, LN0/p;->k:I

    .line 408
    .line 409
    move/from16 v7, v20

    .line 410
    .line 411
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 412
    .line 413
    .line 414
    move-result v19

    .line 415
    move/from16 v20, v0

    .line 416
    .line 417
    invoke-static/range {v19 .. v19}, LN0/v;->d(I)Landroidx/work/a;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    iput-object v0, v5, LN0/p;->l:Landroidx/work/a;

    .line 422
    .line 423
    move/from16 v19, v6

    .line 424
    .line 425
    move/from16 v0, v21

    .line 426
    .line 427
    move/from16 v21, v7

    .line 428
    .line 429
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 430
    .line 431
    .line 432
    move-result-wide v6

    .line 433
    iput-wide v6, v5, LN0/p;->m:J

    .line 434
    .line 435
    move/from16 v6, v22

    .line 436
    .line 437
    move/from16 v22, v8

    .line 438
    .line 439
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 440
    .line 441
    .line 442
    move-result-wide v7

    .line 443
    iput-wide v7, v5, LN0/p;->n:J

    .line 444
    .line 445
    move/from16 v7, v23

    .line 446
    .line 447
    move/from16 v23, v9

    .line 448
    .line 449
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 450
    .line 451
    .line 452
    move-result-wide v8

    .line 453
    iput-wide v8, v5, LN0/p;->o:J

    .line 454
    .line 455
    move v9, v6

    .line 456
    move/from16 v8, v24

    .line 457
    .line 458
    move/from16 v24, v7

    .line 459
    .line 460
    invoke-interface {v3, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 461
    .line 462
    .line 463
    move-result-wide v6

    .line 464
    iput-wide v6, v5, LN0/p;->p:J

    .line 465
    .line 466
    move/from16 v6, v25

    .line 467
    .line 468
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 469
    .line 470
    .line 471
    move-result v7

    .line 472
    if-eqz v7, :cond_4

    .line 473
    .line 474
    const/4 v7, 0x1

    .line 475
    goto :goto_5

    .line 476
    :cond_4
    const/4 v7, 0x0

    .line 477
    :goto_5
    iput-boolean v7, v5, LN0/p;->q:Z

    .line 478
    .line 479
    move/from16 v7, v26

    .line 480
    .line 481
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 482
    .line 483
    .line 484
    move-result v25

    .line 485
    move/from16 v26, v0

    .line 486
    .line 487
    invoke-static/range {v25 .. v25}, LN0/v;->f(I)Landroidx/work/q;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    iput-object v0, v5, LN0/p;->r:Landroidx/work/q;

    .line 492
    .line 493
    iput-object v14, v5, LN0/p;->j:Landroidx/work/c;

    .line 494
    .line 495
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 496
    .line 497
    .line 498
    move/from16 v0, v22

    .line 499
    .line 500
    move/from16 v22, v9

    .line 501
    .line 502
    move/from16 v9, v17

    .line 503
    .line 504
    move/from16 v17, v18

    .line 505
    .line 506
    move/from16 v18, v0

    .line 507
    .line 508
    move/from16 v27, v4

    .line 509
    .line 510
    move/from16 v25, v6

    .line 511
    .line 512
    move/from16 v5, v20

    .line 513
    .line 514
    move/from16 v20, v21

    .line 515
    .line 516
    move/from16 v21, v26

    .line 517
    .line 518
    move/from16 v14, v29

    .line 519
    .line 520
    move/from16 v6, v30

    .line 521
    .line 522
    move/from16 v0, v31

    .line 523
    .line 524
    move/from16 v26, v7

    .line 525
    .line 526
    move/from16 v7, p1

    .line 527
    .line 528
    move/from16 p1, v23

    .line 529
    .line 530
    move/from16 v23, v24

    .line 531
    .line 532
    move/from16 v24, v8

    .line 533
    .line 534
    move v8, v12

    .line 535
    move/from16 v12, v28

    .line 536
    .line 537
    goto/16 :goto_0

    .line 538
    .line 539
    :catchall_0
    move-exception v0

    .line 540
    goto :goto_6

    .line 541
    :cond_5
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 542
    .line 543
    .line 544
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 545
    .line 546
    .line 547
    return-object v1

    .line 548
    :catchall_1
    move-exception v0

    .line 549
    move-object/from16 v16, v1

    .line 550
    .line 551
    :goto_6
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 552
    .line 553
    .line 554
    invoke-virtual/range {v16 .. v16}, Lq0/u;->release()V

    .line 555
    .line 556
    .line 557
    throw v0
.end method

.method public s()I
    .locals 3

    .line 1
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/r;->i:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LN0/r;->a:Lq0/q;

    .line 13
    .line 14
    invoke-virtual {v1}, Lq0/q;->e()V

    .line 15
    .line 16
    .line 17
    :try_start_0
    invoke-interface {v0}, Lu0/k;->R()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, LN0/r;->a:Lq0/q;

    .line 22
    .line 23
    invoke-virtual {v2}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, LN0/r;->a:Lq0/q;

    .line 27
    .line 28
    invoke-virtual {v2}, Lq0/q;->i()V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, LN0/r;->i:Lq0/x;

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 34
    .line 35
    .line 36
    return v1

    .line 37
    :catchall_0
    move-exception v1

    .line 38
    iget-object v2, p0, LN0/r;->a:Lq0/q;

    .line 39
    .line 40
    invoke-virtual {v2}, Lq0/q;->i()V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, LN0/r;->i:Lq0/x;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 46
    .line 47
    .line 48
    throw v1
.end method

.method public t(LN0/p;)V
    .locals 1

    .line 1
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/r;->a:Lq0/q;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, LN0/r;->b:Lq0/i;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lq0/i;->j(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LN0/r;->a:Lq0/q;

    .line 17
    .line 18
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LN0/r;->a:Lq0/q;

    .line 22
    .line 23
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object p0, p0, LN0/r;->a:Lq0/q;

    .line 29
    .line 30
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 31
    .line 32
    .line 33
    throw p1
.end method
