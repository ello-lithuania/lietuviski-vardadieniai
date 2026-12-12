module Main (main) where

import Data.Vardadieniai
import System.Exit (exitFailure)

main :: IO ()
main = do
  let ok = length calendar == 366 && not (null (namesOn 3 4)) && (3, 4) `elem` daysFor "Kazimieras"
  if ok then putStrLn "ok" else exitFailure
