-- POPULATE DOGS TABLE
INSERT INTO DOGS ( DOGNAME, COLOR             )
VALUES           ( 'Brodi', 'black'           ),
                 ( 'Kira',  'blue merle'      ),
                 ( 'Leroy', 'black and white' ),
                 ( 'Clyde', 'black'           ),
                 ( 'Nico',  'black'           ),
                 ( 'Lael',  'blue merle'      );

-- POPULATE OWNERS TABLE
INSERT INTO OWNERS ( OWNERNAME )
VALUES             ( 'Phoenix' ),
                   ( 'William' ),
                   ( 'Gloria'  );

-- POPULATE OWNERSDOGS (JUNCTION) TABLE
INSERT INTO OWNERSDOGS( OWNERID, DOGID )
VALUES                ( 1,       1     ),
                      ( 1,       3     ),
                      ( 1,       6     ),
                      ( 2,       4     ),
                      ( 3,       5     ),
                      ( 3,       2     );