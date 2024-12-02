package util;

import enums.GameMode;
import gui.Views.LeaderBoardView.Highscore;

import java.io.*;
import java.net.URL;
import java.nio.Buffer;

public class FileHandler {

    private FileHandler() {
        // No Instantiation
    }

    public static Highscore[] readScoresFromFile(GameMode gameMode) {
        String header = gameMode.name() + ":", line;

        try (BufferedReader reader = new BufferedReader(new FileReader(getScoresFile()))) {
            while((line = reader.readLine()) != null) {
                if (line.equals(header)) {
                    return readScores(reader);
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }

        throw new IllegalStateException("Something went wrong with reading the scores file");
    }

    private static Highscore[] readScores(BufferedReader reader) throws IOException {
        Highscore[] scores = new Highscore[8];
        for (int i = 0; i < scores.length; i++) {
            scores[i] = new Highscore(reader.readLine());
        }
        return scores;
    }

    public static void writeScoresToFile(Highscore[] scores) {
        StringBuilder sb = new StringBuilder();

        System.out.println("BIst du hier?");
        prepareStringBuilder(sb, scores);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(getScoresFile()))) {
            writer.write(sb.toString());
            writer.newLine();
            writer.flush();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void prepareStringBuilder(StringBuilder sb, Highscore[] scores) {
        String line;

        try (BufferedReader reader = new BufferedReader(new FileReader(getScoresFile()))) {
            while((line = reader.readLine()) != null) {
                // TODO: Make it work with all GameModes
                if (line.contains(GameMode.A_TYPE.name())) {
                    System.out.println("Ich hab ATYPE GEFUNDEN");
                    sb.append(line);
                    updateScoreLines(sb, scores, reader);
                    continue;
                }
                sb.append(line);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void updateScoreLines(StringBuilder builder, Highscore[] scores, BufferedReader reader) throws IOException {
        for (int i = 0; i < scores.length; i++) {
            reader.readLine();
            System.out.println("UPDATING: " + scores[i].getName() + ", " + scores[i].getScore() + "\n");
            builder.append(scores[i].getName() + ", " + scores[i].getScore() + "\n");}
    }

    private static File getScoresFile() {
        URL url = FileHandler.class.getClassLoader().getResource(Constants.SCORES_FILE);
        if (url == null) {
            throw new NullPointerException("Cannot find file 'default_scores.txt'");
        }

        File file = new File(url.getFile());
        if(file.exists()) {
            System.out.println("File exists!");
        }
        else {
            System.out.println("File does not exist!");
        }

        return file;
    }
}
