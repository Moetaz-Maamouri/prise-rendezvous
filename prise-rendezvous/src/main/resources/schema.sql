DO $$
DECLARE
    target_table text;
    sequence_name text;
    is_identity text;
BEGIN
    FOREACH target_table IN ARRAY ARRAY['specialite', 'medecin', 'creneau', 'rendez_vous']
    LOOP
        IF EXISTS (
            SELECT 1
            FROM information_schema.tables
            WHERE table_schema = 'public' AND information_schema.tables.table_name = target_table
        ) THEN
            SELECT c.is_identity
            INTO is_identity
            FROM information_schema.columns c
            WHERE c.table_schema = 'public'
              AND c.table_name = target_table
              AND c.column_name = 'id';

            IF COALESCE(is_identity, 'NO') <> 'YES' THEN
                sequence_name := target_table || '_id_seq';
                EXECUTE format('CREATE SEQUENCE IF NOT EXISTS %I', sequence_name);
                EXECUTE format(
                    'SELECT setval(%L, GREATEST(COALESCE((SELECT MAX(id) FROM %I), 0), 1), (SELECT COUNT(*) > 0 FROM %I))',
                    sequence_name, target_table, target_table
                );
                EXECUTE format(
                    'ALTER TABLE %I ALTER COLUMN id SET DEFAULT nextval(%L)',
                    target_table, sequence_name
                );
                EXECUTE format('ALTER SEQUENCE %I OWNED BY %I.id', sequence_name, target_table);
            END IF;
        END IF;
    END LOOP;
END $$;;
