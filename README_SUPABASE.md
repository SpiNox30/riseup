
## Supabase setup (SQL à coller dans SQL Editor)
```sql
create table if not exists profiles (
  id uuid primary key references auth.users on delete cascade,
  username text,
  role text default 'free' check (role in ('free','premium')),
  created_at timestamp default now()
);
alter table profiles enable row level security;
create policy "read own profile" on profiles for select using (auth.uid() = id);
create policy "insert own profile" on profiles for insert with check (auth.uid() = id);
create policy "update own profile" on profiles for update using (auth.uid() = id) with check (auth.uid() = id);
```
- Mets `role='premium'` sur tes users premium.
- Dans `res/values/secrets.xml` mets ton `supabase_url` et `supabase_anon`.
```
